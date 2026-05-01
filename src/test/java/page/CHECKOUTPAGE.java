package page;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.SAUCEDEMOBASECLASS;

public class CHECKOUTPAGE extends SAUCEDEMOBASECLASS{

	@FindBy(className = "title")   // Page title
    WebElement checkoutTitle;

    @FindBy(id = "first-name")   // Form fields
    WebElement firstName;

    @FindBy(id = "last-name")   // Form fields
    WebElement lastName;

    @FindBy(id = "postal-code")   // Form fields
    WebElement zipCode;

    @FindBy(id = "continue")   // Buttons
    WebElement continueButton;

    @FindBy(id = "finish")   //Finish button
    WebElement finishButton;

    public CHECKOUTPAGE(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public String getCheckoutTitle1() {    //Get title
        return checkoutTitle.getText();
    }

     public void fillDetails(String fname, String lname, String zip) {   //Fill form
        firstName.sendKeys(fname);
        lastName.sendKeys(lname);
        zipCode.sendKeys(zip);
    }

     public void waitForFinishButton() {
         org.openqa.selenium.support.ui.WebDriverWait wait = new org.openqa.selenium.support.ui.WebDriverWait(driver, Duration.ofSeconds(10));

         wait.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf(finishButton));
     }

    public void clickContinue() {   //Click continue
        continueButton.click();
    }

   public void clickFinish() {   //Click finish
        finishButton.click();
    }

}
