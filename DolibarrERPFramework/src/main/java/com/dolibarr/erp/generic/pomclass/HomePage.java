package com.dolibarr.erp.generic.pomclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.dolibarr.erp.generic.webdriverutility.WebdriverUtility;

public class HomePage {
	WebDriver driver;
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
    @FindBy(id="mainmenua_companies")
    private WebElement thirdPartyModule;
	
	public WebElement getThirdPartyModule() {
		return thirdPartyModule;
	}
    
	@FindBy(xpath = "//span[contains(@title,'Logout')]")
	private WebElement logout;

	public WebElement logout() {
		return logout;
	}
}
