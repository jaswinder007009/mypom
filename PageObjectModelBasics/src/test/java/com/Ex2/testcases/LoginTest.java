package com.Ex2.testcases;

import java.util.Hashtable;

import org.testng.annotations.Test;

import com.Ex2.pages.LoginPage;
import com.Ex2.pages.ZohoAppPage;
import com.Ex2.pages.ZohoHomePage;
import com.Ex2.people.PeoplePage;

import utilities.Utilities;

public class LoginTest extends BaseTest{
	
	@Test(dataProviderClass = Utilities.class, dataProvider="dp")
	public void loginTest(Hashtable<String, String> data) throws InterruptedException {
		
		ZohoHomePage zhp = new ZohoHomePage();
	    LoginPage lp = zhp.goToSignIn();
	    ZohoAppPage zap= lp.doLogin(data.get("username"), data.get("password"));
		PeoplePage pp= zap.goToPeoplePage(); 
		pp.PriceQuote();
		
		
	}

}
