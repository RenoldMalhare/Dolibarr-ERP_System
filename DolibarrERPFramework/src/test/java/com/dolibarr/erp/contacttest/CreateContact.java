package com.dolibarr.erp.contacttest;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.dolibarr.erp.generic.fileutility.ExcelUtility;
import com.dolibarr.erp.generic.fileutility.FileUtility;
import com.dolibarr.erp.generic.pomclass.HomePage;
import com.dolibarr.erp.generic.pomclass.LoginPage;
import com.dolibarr.erp.generic.pomclass.NewContactorAddressPage;
import com.dolibarr.erp.generic.pomclass.ThirdPartyPage;
import com.dolibarr.erp.generic.webdriverutility.JavaUtility;

public class CreateContact {
    public static void main(String[] args) throws EncryptedDocumentException, IOException {
        //create object of utility file
      	FileUtility fu = new FileUtility();
     	ExcelUtility eu = new ExcelUtility();
     	JavaUtility ju = new JavaUtility();
    	 //generate random num
     	int randomNum =ju.getRandomNum(1000);
    	
     	String labelName = eu.getDataFromExcel("contact", 1, 0) + randomNum;
     	System.out.println(labelName);
     	WebDriver driver;
    	
     	String Browser= fu.getDataFromPropertiesFile("browser");
     	String Url= fu.getDataFromPropertiesFile("url");
     	String UserName= fu.getDataFromPropertiesFile("username");
    	    String Password= fu.getDataFromPropertiesFile("password");
    	
    	    if(Browser.equals("chrome")) {
    		  driver = new ChromeDriver();
      	}else if(Browser.equals("firefox")) {
    		  driver = new FirefoxDriver();	
     	}else if(Browser.equals("edge")) {
    		  driver = new EdgeDriver();	
    	    }else {
    	     	driver = new ChromeDriver();	
     	}
    	
    	    driver.get(Url);
     	driver.manage().window().maximize();
     	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    	
     	LoginPage lp = new LoginPage(driver);

      	lp.loginToApp(UserName, Password);

    	     HomePage hp = new HomePage(driver);
    	     hp.getThirdPartyModule().click();
    	
        	ThirdPartyPage tp= new ThirdPartyPage(driver);
     	tp.getNewContactorAddress().click();
    	
    	    NewContactorAddressPage ncap = new NewContactorAddressPage(driver);
    	    ncap.getNameorLableTextfield().sendKeys(labelName);
        ncap.getAddBtn().click();
        
        String xp = "//span[@title='Download VCard']//ancestor::div[contains(text(),'"+labelName+"')]";
        String actLabel =  driver.findElement(By.xpath(xp)).getText();

        System.out.println(actLabel);

        if(actLabel.contains(labelName)){
        	   System.out.println(labelName + " Third party created. : Test Pass");
        }else {
        	   System.out.println("Test Fail");
        }
        driver.quit();
	}
}
