package PageObjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponents.AbstractComponents;

public class SellPageObjects extends AbstractComponents{

	public WebDriver driver;

	public SellPageObjects(WebDriver driver) {
		super(driver);
		this.driver = driver;
        PageFactory.initElements(driver, this);

	}
	
	@FindBy(xpath = "//a[normalize-space()='Sell']")
	WebElement sellTab;
	
	public void clickOnSellTab() {
		waitForWebElementToAppear(sellTab);
		sellTab.click();
	}
	
	@FindBy(id = "Search")
	WebElement searchField;
	@FindBy(css = ".predictive-search-item__title")
	List <WebElement> searchList;
	@FindBy(xpath = "//button[@aria-label='Submit']")
	WebElement searchBtn;
	
	public void enterPhoneName(String phoneName) {
		
		waitForWebElementToAppear(searchBtn);
		searchField.sendKeys(phoneName);
	}
	
	public void selectPhoneFromDropdown(String phone) {
		
		int count = searchList.size();
		System.out.println("Total count is " +count);
		
		for(int i=0;i<count;i++) {
			
			String name = searchList.get(i).getText();
			System.out.println("Phone name is " +name);
			
			if(name.contains(phone)) {
				searchList.get(i).click();
				break;
			}
		}
	}
	
	public void clickOnSearchButton() {
		searchBtn.click();
	}
	
	@FindBy(className = "sp-page-title")
	WebElement pageHead;
	
	public String getPageHeader() {
		waitForWebElementToAppear(pageHead);
		String head = pageHead.getText();
		return head;
	}
	
	@FindBy(id = "ExactValueBtn")
	WebElement exactValueBtn;
	
	public void selectItemSummary(String capacity, String network, String condition) {
	String capacityXpath = "//div[@data-value='"+capacity+"']";
	String networkXpath = "//div[@data-value='"+network+"']";	
	String conditionXpath = "//div[@data-value='"+condition+"']";
	
	driver.findElement(By.xpath(capacityXpath)).click();
	driver.findElement(By.xpath(networkXpath)).click();
	driver.findElement(By.xpath(conditionXpath)).click();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	exactValueBtn.click();
	}
	
	@FindBy(id = "question-page-1")
	WebElement questionPage1;
	@FindBy(id = "Yes-option-1-1")
	WebElement radio1;
	@FindBy(id = "No-option-1-2")
	WebElement radio2;
	@FindBy(id = "No-option-1-3")
	WebElement radio3;
	@FindBy(id = "No-option-1-4")
	WebElement radio4;
	
	public void selectDeviceDetails() {		
		waitForWebElementToAppear(questionPage1);
		radio1.click();
		radio2.click();
		radio3.click();
		radio4.click();	
	}
	
	@FindBy(xpath = "//button[@type='submit']/span[text()='Continue']")
	WebElement continueBtn;
	
	public void clickOnContinueButton() {
		waitForWebElementToAppear(continueBtn);
		continueBtn.click();
	}
	
	@FindBy(id = "Noscratches-option-3-1")
	WebElement noScratches;
	@FindBy(id = "Nodents-option-3-2")
	WebElement noDents;
	@FindBy(id = "Nodefectonsideorbackpanel-option-3-3")
	WebElement noDefect;
	@FindBy(id = "Phonenotbent-option-3-4")
	WebElement noBent;
	
	public void selectPhoneBodyCondition() {
		
		waitForWebElementToAppear(noScratches);
		noScratches.click();
		noDents.click();
		noDefect.click();
		noBent.click();
	}
	
	@FindBy(id = "Yes-option-4-1")
	WebElement screenWorking;
	@FindBy(id = "Nospotsonscreen-option-4-2")
	WebElement noSpot;	
	@FindBy(id = "Noline(s)onDisplay-option-4-3")
	WebElement noLine;
	@FindBy(id = "Noscratchesonscreen-option-4-4")
	WebElement noScratch;

	public void selectScreenDefects() {
		
		waitForWebElementToAppear(screenWorking);
		
		screenWorking.click();
		noSpot.click();
		noLine.click();
		noScratch.click();
		
	}
	
	
	

}
