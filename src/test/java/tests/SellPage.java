package tests;

import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.SellPageObjects;
import TestComponents.BaseTest;

public class SellPage extends BaseTest {
	
//	@Test
	public void clickOnSellTab() {
		SellPageObjects sellPage = new SellPageObjects(driver);
		sellPage.clickOnSellTab();
	}
	
//	@Test(dependsOnMethods = "clickOnSellTab")
//	@Test
	public void selectPhone() {
		
		String phoneName = "iPhone 15 Pro Max";
		SellPageObjects sellPage = new SellPageObjects(driver);
		sellPage.clickOnSellTab();
		sellPage.enterPhoneName("iPhone 15");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		sellPage.selectPhoneFromDropdown(phoneName);
		String head = sellPage.getPageHeader();
		Assert.assertTrue(head.contains(phoneName));
	}
	
	public void selectItemSummary() {
		String capacity = "512GB";
		String network = "unlocked";
		String condition = "Excellent";
		selectPhone();
		SellPageObjects sellPage = new SellPageObjects(driver);
		sellPage.selectItemSummary(capacity, network, condition);
	}
	
	public void selectDeviceDetails() {
		SellPageObjects sellPage = new SellPageObjects(driver);
		selectItemSummary();
		sellPage.selectDeviceDetails();
		sellPage.clickOnContinueButton();
	}
	
	public void selectBodyCondition() {
		SellPageObjects sellPage = new SellPageObjects(driver);
		selectDeviceDetails();
		sellPage.clickOnContinueButton();
		sellPage.selectPhoneBodyCondition();
		sellPage.clickOnContinueButton();
	}
	
	@Test
	public void selectScreenDefects() {
		
		SellPageObjects sellPage = new SellPageObjects(driver);
		selectBodyCondition();
		sellPage.selectScreenDefects();
		sellPage.clickOnContinueButton();
	}
	
	
	
	

}
