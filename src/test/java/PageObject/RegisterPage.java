package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BasePage {

	public RegisterPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath="//input[@id='customer.firstName']")
	WebElement txt_firstname;
	public void firstname(String name)
	{
		txt_firstname.sendKeys(name);
	}
	
	@FindBy(xpath="//input[@id='customer.lastName']") 
	WebElement txt_lasttname;
	public void lastname(String name)
	{
		txt_lasttname.sendKeys(name);
	}
	
	@FindBy(xpath="//input[@id='customer.address.street']") 
	WebElement txt_address;
	public void address(String name)
	{
		txt_address.sendKeys(name);
	}
	
	@FindBy(xpath="//input[@id='customer.address.city']") 
	WebElement txt_city;
	public void city(String name)
	{
		txt_city.sendKeys(name);
	}
	
	
	@FindBy(xpath="//input[@id='customer.address.state']") 
	WebElement txt_state;
	public void state(String name)
	{
		txt_state.sendKeys(name);
	}
	
	@FindBy(xpath="//input[@id='customer.address.zipCode']") 
	WebElement txt_zipcode;
	public void zip(String name)
	{
		txt_zipcode.sendKeys(name);
	}
	
	@FindBy(xpath="//input[@id='customer.phoneNumber']") 
	WebElement txt_phone;
	public void phone(String name)
	{
		txt_phone.sendKeys(name);
	}
	
	@FindBy(xpath="//input[@id='customer.ssn']") 
	WebElement txt_ssn;
	public void ssn(String name)
	{
		txt_ssn.sendKeys(name);
	}
	
	@FindBy(xpath="//input[@id='customer.username']") 
	WebElement txt_username;
	public void username(String name)
	{
		txt_username.sendKeys(name);
	}
	
	@FindBy(xpath="//input[@id='customer.password']") 
	WebElement txt_password;
	public void password(String name)
	{
		txt_password.sendKeys(name);
	}
	
	@FindBy(xpath="//input[@id='repeatedPassword']") 
	WebElement txt_confirm;
	public void confirm(String name)
	{
		txt_confirm.sendKeys(name);
	}
	
	@FindBy(xpath="//input[@value='Register']") 
	WebElement btn_register;
	public void clickRegister()
	{
		btn_register.click();
	}
	
}
