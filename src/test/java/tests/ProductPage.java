package tests;


import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.HomePageObjects;
import PageObjects.ProductPageObjects;
import TestComponents.BaseTest;

public class ProductPage extends BaseTest{
	
	@Test
	public void selectProductSpecifications() throws InterruptedException, IOException  {
		HomePageObjects homepage = new HomePageObjects(driver);
		homepage.clickOnFindMoreDealsButton("iPhone");
		homepage.selectPhoneFromGrid("iPhone 16 Refurbished");
		String head = homepage.getProductHeading();
		Assert.assertEquals("iPhone 16 Refurbished", head, "Product heading is not matched");
		ProductPageObjects productPage = new ProductPageObjects(driver);
		productPage.selectProductColor("green");
		productPage.selectProductStorage(512, "gb");
		homepage.clickOnGotItButton();
		productPage.selectProductCondition("Average");
	}
	
//	@Test
	public void addProductToCart() throws InterruptedException, IOException {
		selectProductSpecifications();
		ProductPageObjects productpage = new ProductPageObjects(driver);
		productpage.clickOnButton("Add to Cart");
	}

}
