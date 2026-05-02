package com.dolibarr.erp.thirdpartytest;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.dolibarr.erp.generic.fileutility.ExcelUtility;
import com.dolibarr.erp.generic.fileutility.FileUtility;
import com.dolibarr.erp.generic.pomclass.HomePage;
import com.dolibarr.erp.generic.pomclass.LoginPage;
import com.dolibarr.erp.generic.pomclass.NewThirdPartyPage;
import com.dolibarr.erp.generic.pomclass.ThirdPartyPage;
import com.dolibarr.erp.generic.webdriverutility.JavaUtility;

public class CreateThirdPartyAsCustomer {
    public static void main(String[] args) throws IOException {
	    //create object of utility file
	FileUtility fu = new FileUtility();
	ExcelUtility eu = new ExcelUtility();
	JavaUtility ju = new JavaUtility();
	//generate random num
	int randomNum =ju.getRandomNum(1000);
	
	String companyName = eu.getDataFromExcel("thirdparty", 1, 2) + randomNum;
	System.out.println(companyName);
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
	tp.getNewThirdParty().click();
	
	NewThirdPartyPage ntp = new NewThirdPartyPage(driver);
	ntp.getNameTextfield().sendKeys(companyName);
	ntp.selectProspect("Customer");
	ntp.selectVendor("No");
	ntp.getSaveBtn().click();
	
    String title = driver.getTitle();

    System.out.println(title);

    if(title.contains(companyName)){
    	   System.out.println(companyName + " Third party created. : Test Pass");
    }else {
    	   System.out.println("Test Fail");
    }
    driver.quit();
} 

}
