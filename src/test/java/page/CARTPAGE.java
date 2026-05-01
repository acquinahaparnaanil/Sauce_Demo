package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.SAUCEDEMOBASECLASS;

public class CARTPAGE extends SAUCEDEMOBASECLASS{

	@FindBy(className = "title")   // "Your Cart" title
    WebElement cartTitle;

   @FindBy(id = "remove-sauce-labs-backpack")   // Remove button
    WebElement removeButton;

   @FindBy(id = "continue-shopping")   // Continue shopping button
    WebElement continueShoppingButton;

    @FindBy(id = "checkout")   // Checkout button
    WebElement checkoutButton;

    public CARTPAGE(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public String getCartTitle() {   // Get "Your Cart" text
        return cartTitle.getText();
    }

   public String getRemoveText() {    // Get Remove button text
        return removeButton.getText();
    }

   public boolean isContinueShoppingDisplayed() {   // Check Continue Shopping displayed
        return continueShoppingButton.isDisplayed();
    }

    public void clickCheckout() {   // Click Checkout
        checkoutButton.click();
    }

}

