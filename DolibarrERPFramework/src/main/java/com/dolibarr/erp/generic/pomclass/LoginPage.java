package com.dolibarr.erp.generic.pomclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class LoginPage {
    @FindBy(id = "username")
    private WebElement loginId;
    @FindBy(id="password")
    public WebElement password;
    @FindBy(xpath ="//input[@value='  Login  ']")
    public WebElement loginbtn;
    
    WebDriver driver;
    
    public LoginPage(WebDriver driver) {
    	    this.driver = driver;
    	    PageFactory.initElements(driver, this);
    }
    //getter methods
	public WebElement getLoginId() {
		return loginId;
	}
	public WebElement getPassword() {
		return password;
	}
	public WebElement getLoginbtn() {
		return loginbtn;
	}
	
	public void loginToApp(String username, String password) {
		this.loginId.sendKeys(username);
		this.password.sendKeys(password);
		this.loginbtn.click();
	}
    
}
