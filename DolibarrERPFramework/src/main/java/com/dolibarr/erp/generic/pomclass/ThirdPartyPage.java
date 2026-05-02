package com.dolibarr.erp.generic.pomclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ThirdPartyPage {
	
    public ThirdPartyPage(WebDriver driver) {
    	    PageFactory.initElements(driver, this);
    }

	@FindBy(linkText = "New Third Party")
    private WebElement newThirdParty;

	public WebElement getNewThirdParty() {
		return newThirdParty;
	}
	
	@FindBy(linkText = "New Contact/Address")
	private WebElement newContactorAddress;
	
	public WebElement getNewContactorAddress() {
		return newContactorAddress;
	}
    
    
}
