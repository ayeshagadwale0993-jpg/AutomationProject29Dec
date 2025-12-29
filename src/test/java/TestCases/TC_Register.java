package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObject.HomePage;
import PageObject.RegisterPage;
import TestBase.BaseClass;

public class TC_Register extends BaseClass {

	@Test(groups = {"regression"})
	
	public void Register()
	{
		logger.info("Starting of HomePage");
		
		//create object
		HomePage hp = new HomePage(driver);
		   hp.clickRegister();
		   logger.info("Starting of RegisterPage");
		 RegisterPage rp = new RegisterPage(driver);
		          rp.firstname("Ayesha");
		          rp.lastname("Gadwale");
		          rp.address("Pune");
		          rp.city("PuneCity");
		          rp.state("Maharashtra");
		          rp.zip("411040");
		          rp.phone("1234567890");
		          rp.ssn("123"); //security number
		          rp.username("ayeshagd");
		          rp.password("asdf123");
		          rp.confirm("asdf123");
		          rp.clickRegister();
		          
		          logger.info("Validation of register Page");
		          
		          String expectedTitle = "ParaBank | Customer Created";
		          String actualTitle = driver.getTitle();
		          
		          if(expectedTitle.equals(actualTitle))
		          {
		        	  System.out.println("testcase passed");
		          Assert.assertEquals(actualTitle,expectedTitle);
		          
		          }
		          else
		          {
		        	  System.out.println("Test case failed");
		          }
		          
		          
		          
		          logger.info("End of Homepage");
		   
		   //run testng - account gets created
		   //sequence ---> baseclass -> annotation @beforeclass -> @test -> TC_register -> homepage object will call -> registerpage object will call -> fill the data as given in TC -> @afterclass 
		          //always run from TC
	}
	
}
