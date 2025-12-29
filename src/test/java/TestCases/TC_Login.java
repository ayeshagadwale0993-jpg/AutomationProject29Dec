package TestCases;

import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import PageObject.HomePage;
import PageObject.MyAccountPage;
import TestBase.BaseClass;

public class TC_Login extends BaseClass {

	@Test(groups = {"sanity"})
	public void Login()
	{
		logger.info("Starting the login test case");
		
		try
		{
			//Step 1- enter username and password
			HomePage hp = new HomePage(driver);
			logger.info("Starting of HomePage");
			hp.setUsername(p.getProperty("username")); //from config.properties file
			hp.setPassword(p.getProperty("password")); //from config.properties file
			hp.clicklogin();
			
			//Step2 - Verify My Account Page is getting displayed
			logger.info("Starting of My Account page");
			MyAccountPage macc = new MyAccountPage(driver);
			boolean targetPage = macc.isMyAccountPageexist();
			Assert.assertTrue(targetPage, "Welcome Automation Testing");
			logger.info("Login test case passed!");
	
		}catch(Exception e)
		{
			logger.error("Login test case failed due to exception: "+e.getMessage());
			Assert.fail("Test case failed due to exception: "+e.getMessage());
		}
		
		logger.info("Finished the login test case");
		
		
	}
	
}
