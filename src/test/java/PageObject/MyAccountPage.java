package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage {

	public MyAccountPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	//welcome message to verify
	@FindBy(xpath = "//p[@class='smallText']")
	WebElement msgheading;
	
	//logout to verify
	@FindBy(xpath = "//a[normalize-space()='Log Out']")
	WebElement btnlogout;
	
	public void clicklogout()
	{
		btnlogout.click();
	}
	
	public boolean isMyAccountPageexist()
	{
		try
		{
			return(msgheading.isDisplayed());
		}
		catch(Exception e)
		{
			return false;
		}
	}
	
}
