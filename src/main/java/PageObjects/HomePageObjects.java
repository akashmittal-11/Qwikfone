package PageObjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponents.AbstractComponents;

public class HomePageObjects extends AbstractComponents {
	WebDriver driver;
	
	public HomePageObjects(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//a[text()='Shop']")
	WebElement shopLink;
	By shop = By.xpath("//a[text()='Shop']");
	
	public boolean isHomePageDisplayed() {
		waitForElementToAppear(shop);
		boolean isLinkDisplayed = shopLink.isDisplayed();
		return isLinkDisplayed;
	}
	
	public void selectPhoneFromHeader(String link, String phoneName) {
		mouseHoverOnLink(link);
		String css_linkname = ".gm-orientation-vertical a[title='"+phoneName+"']";
		System.out.println("Css is "+css_linkname);
		driver.findElement(By.cssSelector(css_linkname)).click();
	}
	
	@FindBy(css = ".gsbUplrwEM div h2")
	List<WebElement> phoneNames;
	@FindBy(css = ".gp-w-full img")
	List <WebElement> links;
	By head = By.cssSelector("#gFn3rpy7-t h2");
	public void selectPhoneFromGrid(String phoneName) {
		
		waitForElementToAppear(head);
		int count = phoneNames.size();
		System.out.println("Number of links are: "+count);
		int i;
		for(i=0;i<=count;i++) {
		String name = phoneNames.get(i).getText();
		System.out.println("Phone name at "+i+":" +name);
		if(name.contains(phoneName)) {
			System.out.println("Match Found");
			links.get(i).click();
			break;
		}
		}
	}
	
	@FindBy(css = ".gjRFUaHhLT h1")
	WebElement productHeading;
	
	public String getProductHeading() {
		
		String head = productHeading.getText();
		System.out.println("Product heading is: " +head);
		
		return head;
	}
	
	By button = By.xpath("//p[text()='Find More Deals']");
			
	
	@FindBy(css =  ".gp-inline-flex span")
	List<WebElement> findMoreDealsBtn;
	
	public void clickOnFindMoreDealsButton(String buttonName) {
		

		System.out.println("Button count is: " +findMoreDealsBtn.size());
		 int i= 0;

		if(buttonName.equalsIgnoreCase("iPhone")) {
			i=0;		
		}
		
		else if (buttonName.equalsIgnoreCase("Samsung")) {
			i=1;
		}
		
		else if(buttonName.equalsIgnoreCase("Google")){
			i=2;
		}
					
		WebElement element = findMoreDealsBtn.get(i);
		waitForWebElementToAppear(element);
		Actions actions = new Actions(driver);
		actions.scrollToElement(element).perform();
		waitForWebElementToClickable(element);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		element.click();

}

	@FindBy(xpath = "//button[text()='Got it']")
	WebElement gotItBtn;
	public void clickOnGotItButton() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		if(gotItBtn.isDisplayed()) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			waitForWebElementToClickable(gotItBtn);
			gotItBtn.click();
		}

	}
	
}
