package test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.SAUCEDEMOBASECLASS;
import utility.ConfigReader;
import utility.EXCELUTILITY;

public class LOGINTEST extends SAUCEDEMOBASECLASS{

	@Test(priority = 1)
	public void titleVerification() {
	    test = extent.createTest("Title Test");
	    String actualTitle = driver.getTitle();
	    Assert.assertEquals(actualTitle, "Swag Labs");
	}

	@Test(priority = 3)
	public void loginTest() {
	    test = extent.createTest("Valid Login Test");

	   // LOGIN.setValues("standard_user", "secret_sauce");
	    String UserName = ConfigReader.getProperty("username");
	    String Passcode = ConfigReader.getProperty("password");
	    System.out.println("username " + UserName);
	    System.out.println("password " + Passcode);
	    LOGIN.setValues(UserName, Passcode);
	    LOGIN.loginClick();

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	    wait.until(ExpectedConditions.urlContains("inventory"));

	    String actualUrl = driver.getCurrentUrl();
	    Assert.assertTrue(actualUrl.contains("inventory"));
	}

	@Test(priority = 2)
	public void invalidLoginTest() {
	    test = extent.createTest("Invalid Login Test");

	    LOGIN.setValues("sauceuser", "saucedemo");
	    LOGIN.loginClick();

	    String errorMsg = driver.findElement(By.xpath("//h3[@data-test='error']")).getText();
	    Assert.assertTrue(errorMsg.contains("Username and password do not match"));
	}
	
	@DataProvider(name="loginData")
	 
	 public Object[][] getData() throws Exception{
		 
		 String path ="C:\\Users\\ACQUINAH\\Downloads\\DataTest2.xlsx";
				 
				 return EXCELUTILITY.getData(path,"Sheet1");
		 
	 }
	 
	 @Test(priority =0,dataProvider = "loginData")
	 public void validLoginTest(String username,String password)
	 {
		 driver.get("https://www.saucedemo.com"); 
		 test = extent.createTest("Data Driven Test"+username);
		 LOGIN.setValues(username, password);
		 LOGIN.loginClick();
		 System.out.println("Executed for:"+username);
		 
	 }
	
}
