package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import AbstractComponents.AbstractComponents;

public class FooterPageObjects extends AbstractComponents  {

    public WebDriver driver;

    public FooterPageObjects(WebDriver driver){
        super(driver);
        this.driver = driver;
    }

    public void clickOnHelpFooterLink(String linkName){
        String xpath = "//a[text()='"+linkName+"']";
        driver.findElement(By.xpath(xpath)).click();
    }

    public void clickOnUseFulFooterLink(String linkName){
        String xpath = "//a[normalize-space()='"+linkName+"']";
        driver.findElement(By.xpath(xpath)).click();
    }

    public String getPageUrl(){
        String url = driver.getCurrentUrl();
        System.out.println("Page URL is: " +url );
        return url;
    }

    
}
