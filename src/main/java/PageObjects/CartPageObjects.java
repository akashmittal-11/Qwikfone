package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponents.AbstractComponents;

public class CartPageObjects extends AbstractComponents {

    public WebDriver driver;
    public CartPageObjects(WebDriver driver){
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = ".cart-header h1")
    WebElement pageHead;

    public String getPageHead(){
        waitForWebElementToAppear(pageHead);
        return pageHead.getText();
    }
    
}
