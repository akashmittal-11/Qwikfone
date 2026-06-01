package PageObjects;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponents.AbstractComponents;

public class ProductPageObjects extends AbstractComponents{

	public WebDriver driver;
	public ProductPageObjects(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements( driver,this);
	}
	
	public void selectProductColor(String color) {
	String id = "colour-"+color+"";
	WebElement phoneColor = driver.findElement(By.id(id));
	waitForWebElementToClickable(phoneColor);
	phoneColor.click();
	
	}
	
	public void selectProductStorage(int memory, String storage) {
		String id = "value-wrapper-storage-"+memory+"-"+storage+"";
		WebElement phoneStorage = driver.findElement(By.id(id));
		waitForWebElementToClickable(phoneStorage);
		phoneStorage.click();		
	}


	public void selectProductCondition(String condition) {
		String xpath = "//div[@option-name-value='"+condition+"']";
		Actions action = new Actions(driver);
		WebElement phone_condition = driver.findElement(By.xpath(xpath));
		action.scrollToElement(phone_condition);
		waitForWebElementToClickable(phone_condition);
		phone_condition.click();
	}
	
	public void clickOnButton(String button) {
		String xpath = "//button[@aria-label='"+button+"']";
		driver.findElement(By.xpath(xpath)).click();
	}

	@FindBy(css = ".confirm")
	WebElement confirmAndContinueBtn;

	public boolean isConfirmBtnDisplayed(){

		waitForWebElementToAppear(confirmAndContinueBtn);
		return confirmAndContinueBtn.isDisplayed();
	} 

	public void clickOnConfirmAndContinueBtn(){

		confirmAndContinueBtn.click();
	}
	
	


}
