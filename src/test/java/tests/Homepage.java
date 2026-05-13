package tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.HomePageObjects;
import TestComponents.BaseTest;

public class Homepage extends BaseTest{
		
	


//		@Test
	public void selectPhoneFromHeader() throws IOException {
//		goToURL();
		HomePageObjects homePageObjects = new HomePageObjects(driver);
		homePageObjects.selectPhoneFromHeader("iPhone", "iPhone 14");
		String head = homePageObjects.getProductHeading();
		Assert.assertEquals("iPhone 14 Refurbished", head, "Product heading is not matched");
	}
	
	@Test
	public void selectIphonefromGrid()  {
//		goToURL();
		HomePageObjects homepage = new HomePageObjects(driver);
		homepage.clickOnFindMoreDealsButton("iPhone");
		homepage.selectPhoneFromGrid("iPhone 16 Refurbished");
		String head = homepage.getProductHeading();
		Assert.assertEquals("iPhone 16 Refurbished", head, "Product heading is not matched");
	}
	
//	@Test
	public void selectSamsungPhonefromGrid()  {
//		goToURL();
		HomePageObjects homepage = new HomePageObjects(driver);
		homepage.clickOnFindMoreDealsButton("Samsung");
		homepage.selectPhoneFromGrid("Galaxy S21 Refurbished");
		String head = homepage.getProductHeading();
		Assert.assertEquals("Galaxy S21 Refurbished", head, "Product heading is not matched");
	}
	
//	@Test
	public void selectGooglePhone() {
//		goToURL();
		HomePageObjects homepage = new HomePageObjects(driver);
		homepage.clickOnFindMoreDealsButton("Google");
		homepage.selectPhoneFromGrid("Google Pixel 9 Refurbished");
		String head = homepage.getProductHeading();
		Assert.assertEquals("Google Pixel 9 Refurbished", head, "Product heading is not matched");
	}
	
	
	
	

}