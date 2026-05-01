package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.SAUCEDEMOBASECLASS;

public class HOMETEST extends SAUCEDEMOBASECLASS{

	    @Test(priority = 1)
	       public void verifyProductsText() {
	            test = extent.createTest("Verify Products Text");

	            Assert.assertEquals(HOME.getProductsText(), "Products");
	        }

	        @Test(priority = 2)
	        public void verifyLinksCount() {
	            test = extent.createTest("Verify Links Count");

	            int count = HOME.getLinkCount();
	            System.out.println("Total links: " + count);

	            Assert.assertTrue(count > 0, "No links found on homepage");
	        }

	        @Test(priority = 3)
	        public void verifyDropdown() {
	            test = extent.createTest("Verify Dropdown");

	            HOME.selectLowToHigh();
	        }

	        @Test(priority = 4)
	        public void verifyAddToCart() {
	            test = extent.createTest("Verify Add To Cart");

	            Assert.assertTrue(HOME.isAddToCartEnabled());
	            
	            HOME.clickAddToCart();
	        }

	        @Test(priority = 5)
	        public void verifyCartNavigation() {
	            test = extent.createTest("Verify Cart Navigation");

	            HOME.clickCart();
	        }
	    
	    }
	

