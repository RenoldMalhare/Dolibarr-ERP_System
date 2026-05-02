package com.dolibarr.erp.generic.pomclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NewContactorAddressPage {
    
    public NewContactorAddressPage(WebDriver driver) {
	    PageFactory.initElements(driver, this);
	}

	@FindBy(id="lastname")
    private WebElement nameorLableTextfield;
	
    @FindBy(name = "add")
    private WebElement addBtn;
    
    @FindBy(id="title")
    private WebElement jobPositionTextfield;
    
	public WebElement getNameorLableTextfield() {
		return nameorLableTextfield;
	}
	public WebElement getAddBtn() {
		return addBtn;
	}
	public WebElement getJobPositionTextfield() {
		return jobPositionTextfield;
	}
    
}
