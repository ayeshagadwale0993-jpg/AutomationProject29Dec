package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

	public HomePage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath = "//a[normalize-space()='Register']")
	WebElement registerbutton;
	
	public void clickRegister()
	{
		registerbutton.click();
	}
	
	//to verify login
	
	@FindBy(xpath = "//input[@name='username']")
	WebElement loginusername;
	
	public void setUsername(String uname)
	{
		loginusername.clear();
		loginusername.sendKeys(uname);
	}
	
	@FindBy(xpath = "//input[@name='password']")
	WebElement loginpassword;
	
	public void setPassword(String pwd)
	{
		loginpassword.clear();
		loginpassword.sendKeys(pwd);
	}
	
	@FindBy(xpath = "//input[@value='Log In']")
	WebElement btnlogin;
	
	public void clicklogin()
	{
		btnlogin.click();
	}
	
}
