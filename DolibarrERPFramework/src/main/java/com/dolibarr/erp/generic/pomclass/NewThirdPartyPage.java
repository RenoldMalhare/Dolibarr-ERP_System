package com.dolibarr.erp.generic.pomclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class NewThirdPartyPage {
	public NewThirdPartyPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
    @FindBy(id = "name")
    private WebElement nameTextfield;
    
    public WebElement getNameTextfield() {
		return nameTextfield;
	}

	public WebElement getProspectDropdown() {
		return prospectDropdown;
	}

	public WebElement getVendorDropdown() {
		return vendorDropdown;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	@FindBy(id = "customerprospect")
    private WebElement prospectDropdown;
    public void selectProspect(String option) {
    	    Select s = new Select(prospectDropdown);
    	    s.selectByVisibleText(option);
    }
    
    @FindBy(id = "fournisseur")
    private WebElement vendorDropdown;
    public void selectVendor(String option) {
    	    Select s = new Select(vendorDropdown);
    	    s.selectByVisibleText(option);
    }
    
    @FindBy(name = "save")
    private WebElement saveBtn;
    
    
}
