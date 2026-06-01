package tests;


import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.CartPageObjects;
import PageObjects.HomePageObjects;
import PageObjects.ProductPageObjects;
import TestComponents.BaseTest;

public class ProductPage extends BaseTest{
	
	// @Test
	public void selectProductSpecifications() throws InterruptedException, IOException  {
		HomePageObjects homepage = new HomePageObjects(driver);
		homepage.clickOnGotItButton();
		homepage.clickOnFindMoreDealsButton("iPhone");
		homepage.selectPhoneFromGrid("iPhone 16 Refurbished");
		String head = homepage.getProductHeading();
		Assert.assertEquals("iPhone 16 Refurbished", head, "Product heading is not matched");
		ProductPageObjects productPage = new ProductPageObjects(driver);
		productPage.selectProductColor("green");
		productPage.selectProductStorage(512, "gb");
		productPage.selectProductCondition("Average");
	}
	
	// @Test
	public void addtoCartBtn() throws InterruptedException, IOException {
		selectProductSpecifications();
		ProductPageObjects productpage = new ProductPageObjects(driver);
		productpage.clickOnButton("Add to cart");
		boolean btn = productpage.isConfirmBtnDisplayed();
		Assert.assertEquals(btn, true);
	}

	@Test
	public void addProductToCart() throws InterruptedException, IOException{
		addtoCartBtn();
		ProductPageObjects productpage = new ProductPageObjects(driver);
		productpage.clickOnConfirmAndContinueBtn();
		CartPageObjects cartpage = new CartPageObjects(driver);
		String head = cartpage.getPageHead();
		Assert.assertEquals(head, "Your cart");
	}

}
