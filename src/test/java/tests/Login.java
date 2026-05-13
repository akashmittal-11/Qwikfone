package tests;


import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.LoginPageObjects;
import PageObjects.ProfilePageObjects;
import TestComponents.BaseTest;

public class Login extends BaseTest{

	@Test
	public void loginApplication() {
		LoginPageObjects loginpage = new LoginPageObjects(driver);
		loginpage.clickOnProfileIcon();
		loginpage.login("akash@yopmail.com", "Hosting@123");
		ProfilePageObjects profilepage = new ProfilePageObjects(driver);
		String head = profilepage.getPageHead();
		Assert.assertEquals(head, "My Account", "Incorrect Page");
		}
	

}
