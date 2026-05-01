package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.SAUCEDEMOBASECLASS;

public class CARTTEST extends SAUCEDEMOBASECLASS{

	@Test(priority = 1)
	public void cartPageTest() {
		
		test = extent.createTest("Cart Page Test");
		Assert.assertEquals(CART.getCartTitle(), "Your Cart");   //Verify 'Your Cart' text
	}
	
	@Test(priority = 2)
	public void removeTest() {
		
		Assert.assertEquals(CART.getRemoveText(), "Remove");   //Verify 'Remove' text
	}
	
	@Test(priority = 3)
	public void continueShoppingTest() {
		
		Assert.assertTrue(CART.isContinueShoppingDisplayed());   //Verify 'Continue Shopping' text
	}
	
	@Test(priority = 4)
	public void checkOut() {
		
		CART.clickCheckout();   //Click chechout
	}
	
}
