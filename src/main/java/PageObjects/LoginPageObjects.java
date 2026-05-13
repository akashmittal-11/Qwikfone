package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import AbstractComponents.AbstractComponents;

public class LoginPageObjects extends AbstractComponents {
	
	WebDriver driver;
	public LoginPageObjects(WebDriver driver){
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	public void gotoUrl(String url) {
		driver.get(url);
	}
	
	@FindBy(css = ".site-header__account")
	WebElement profileIcon;
	By profile = By.cssSelector(".site-header__account");
	
	public void clickOnProfileIcon() {
		waitForElementToAppear(profile);
		profileIcon.click();
	}
	
	By head = By.id("LoginHeading");
	@FindBy(id = "LoginHeading")
	WebElement pageHead;
	
	public String getHead() {
		waitForElementToAppear(head);
		String heading = pageHead.getText();
		return heading;
	}

	@FindBy(id="CustomerEmail")
	WebElement emailField;
	@FindBy(id="CustomerPassword")
	WebElement passwordField;
	@FindBy(xpath ="//input[@type='submit']")
	WebElement loginBtn;
	
	public void login(String email,String pass) {
		emailField.sendKeys(email);
		passwordField.sendKeys(pass);
		loginBtn.click();
	}
	

}
