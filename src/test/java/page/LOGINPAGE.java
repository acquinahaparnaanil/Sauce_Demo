package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.SAUCEDEMOBASECLASS;

public class LOGINPAGE extends SAUCEDEMOBASECLASS{

	@FindBy(id="user-name")
	WebElement sdUsername;
	@FindBy(id="password")
	WebElement sdPassword;
	@FindBy(id="login-button")
	WebElement sdloginButton;
	
	public LOGINPAGE(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	public void setValues(String USERNAME, String PASSWORD)
	{
		
		sdUsername.clear();
		sdUsername.sendKeys(USERNAME);
		sdPassword.clear();
		sdPassword.sendKeys(PASSWORD);
	}
	
	public void loginClick()
	{
		sdloginButton.click();
	}
}
