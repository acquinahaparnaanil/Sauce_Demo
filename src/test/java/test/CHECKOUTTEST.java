package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.SAUCEDEMOBASECLASS;

public class CHECKOUTTEST extends SAUCEDEMOBASECLASS{

	@Test(priority = 1)
	public void checkoutTest() {
		
		test = extent.createTest("Checkout Test");
		
		Assert.assertEquals(CHECKOUT.getCheckoutTitle1(), "Checkout: Your Information");   //Verify Title
	}
	
	@Test(priority = 2)
	public void checkoutDetails() {
		CHECKOUT.fillDetails("Acquinah Aparna", "Anil", "682314");   //Fill Details
	}
	
	@Test(priority = 3)
	public void checkoutCompletion() {
		CHECKOUT.clickContinue();
		CHECKOUT.clickFinish();
	}
	
}
