package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponents.AbstractComponents;

public class ProfilePageObjects extends AbstractComponents{

	public WebDriver driver;
	
	public ProfilePageObjects(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = ".title-account-order")
	WebElement pageHeading;
	By head = By.cssSelector(".title-account-order");
	
	public String getPageHead() {
		
		waitForElementToAppear(head);
		String heading = pageHeading.getText();
		return heading;
	}
	
	
	
	

}
