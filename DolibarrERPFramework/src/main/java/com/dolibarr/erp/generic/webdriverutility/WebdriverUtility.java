package com.dolibarr.erp.generic.webdriverutility;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebdriverUtility {
	public void waitForPageToLoad(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	public void navigateToUrl(WebDriver driver, String url) {
		driver.get(url);
	}

	public void maximizeWebpage(WebDriver driver) {
		driver.manage().window().maximize();;
	}
    
    public void waitForElementPresent(WebDriver driver, WebElement element) {
    	     WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    	     wait.until(ExpectedConditions.visibilityOf(element));
    }
    
    public void switchNewBrowserTab(WebDriver driver, String partialURL) {
    	     Set<String> set = driver.getWindowHandles();
    	     Iterator<String> it= set.iterator();
    	     
    	     while(it.hasNext()) {
    	    	    String windowID = it.next();
    	    	    driver.switchTo().window(windowID);
    	    	    String actUrl = driver.getCurrentUrl();
    	    	    if(actUrl.contains(partialURL)) {
    	    	    	   break;   
    	    	    }
    	     }
    }
}
