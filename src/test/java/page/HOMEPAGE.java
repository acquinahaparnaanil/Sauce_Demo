package page;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import base.SAUCEDEMOBASECLASS;

public class HOMEPAGE extends SAUCEDEMOBASECLASS{

	    @FindBy(className = "title")   //Product text
	    WebElement productsText;

	    @FindBy(tagName = "a")   // Links
	    List<WebElement> links;

	    @FindBy(className = "product_sort_container")   // Price dropdown
	    WebElement priceDropdown;

	    @FindBy(id = "add-to-cart-sauce-labs-backpack")   // Add to cart button
	    WebElement addToCartButton;

	    @FindBy(className = "shopping_cart_link")    // Cart icon
	    WebElement cartIcon;

	    public HOMEPAGE(WebDriver driver) {
	        PageFactory.initElements(driver, this);
	    }

	    public String getProductsText() {   //Get products text
	        return productsText.getText();
	    }

	    public int getLinkCount() {   //Get link count
	        return links.size();
	    }

	    public void selectLowToHigh() {    // Dropdown selection
	        Select dd = new Select(priceDropdown);
	        dd.selectByValue("lohi");
	    }

	    public boolean isAddToCartEnabled() {   // Add to cart enabled
	        return addToCartButton.isEnabled();
	    }

	    
	    public void clickAddToCart() {   //Click add to cart
	        addToCartButton.click();
	    }

	    public void clickCart() {   // Click cart
	        cartIcon.click();
			
		}
	}

