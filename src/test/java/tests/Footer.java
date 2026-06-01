package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.FooterPageObjects;
import TestComponents.BaseTest;

public class Footer extends BaseTest {
    

    // @Test
    public void clickOnMyAccountLink(){
        FooterPageObjects footerPageObjects = new FooterPageObjects(driver);
        footerPageObjects.clickOnHelpFooterLink("My Account");
        String pageUrl = footerPageObjects.getPageUrl();
        System.out.println("get Page url is: "+pageUrl);
        Assert.assertTrue(pageUrl.contains("account"));
    }

    @Test
    public void clickOnAboutUsLink(){
        FooterPageObjects footerPageObjects = new FooterPageObjects(driver);
        footerPageObjects.clickOnHelpFooterLink("About Us");
        String pageUrl = footerPageObjects.getPageUrl();
        System.out.println("get About us Page url is: "+pageUrl);
        Assert.assertTrue(pageUrl.contains("about-us"));

    }

    // @Test
    public void clickOnBlogLink(){
        FooterPageObjects footerPageObjects = new FooterPageObjects(driver);
        footerPageObjects.clickOnHelpFooterLink("Blog");
        String pageUrl = footerPageObjects.getPageUrl();
        System.out.println("get Page url is: "+pageUrl);
        Assert.assertTrue(pageUrl.contains("blogs"));

    }
    
    // @Test
    public void clickOnReturnPolicyLink(){
        FooterPageObjects footerPageObjects = new FooterPageObjects(driver);
        footerPageObjects.clickOnHelpFooterLink("Returns (Returns Policy)");
        String pageUrl = footerPageObjects.getPageUrl();
        System.out.println("get Page url is: "+pageUrl);
        Assert.assertTrue(pageUrl.contains("return-policy"));

    }

    // @Test
    public void clickOnFAQsLink(){
        FooterPageObjects footerPageObjects = new FooterPageObjects(driver);
        footerPageObjects.clickOnHelpFooterLink("Faqs");
        String pageUrl = footerPageObjects.getPageUrl();
        System.out.println("get Page url is: "+pageUrl);
        Assert.assertTrue(pageUrl.contains("faq"));
    }

    // @Test
        public void clickOnDeliveryPolicyLink(){
        FooterPageObjects footerPageObjects = new FooterPageObjects(driver);
        footerPageObjects.clickOnUseFulFooterLink("Delivery Policy");
        String pageUrl = footerPageObjects.getPageUrl();
        System.out.println("get Page url is: "+pageUrl);
        Assert.assertTrue(pageUrl.contains("delivery-policy"));
    }

    // @Test
    public void clickOnPrivacyPolicyLink(){
        FooterPageObjects footerPageObjects = new FooterPageObjects(driver);
        footerPageObjects.clickOnUseFulFooterLink("Privacy Policy");
        String pageUrl = footerPageObjects.getPageUrl();
        System.out.println("get Page url is: "+pageUrl);
        Assert.assertTrue(pageUrl.contains("privacy-policy"));
    }

    // @Test
    public void clickOnPayPalCreditLink(){
        FooterPageObjects footerPageObjects = new FooterPageObjects(driver);
        footerPageObjects.clickOnUseFulFooterLink("Pay with PayPal Credit");
        String pageUrl = footerPageObjects.getPageUrl();
        System.out.println("get Page url is: "+pageUrl);
        Assert.assertTrue(pageUrl.contains("paypal-credit"));
    }

    // @Test
    public void clickOnTermsAndConditionLink(){
        FooterPageObjects footerPageObjects = new FooterPageObjects(driver);
        footerPageObjects.clickOnUseFulFooterLink("Terms & Conditions");
        String pageUrl = footerPageObjects.getPageUrl();
        System.out.println("get Page url is: "+pageUrl);
        Assert.assertTrue(pageUrl.contains("terms-conditions"));
    }

}
