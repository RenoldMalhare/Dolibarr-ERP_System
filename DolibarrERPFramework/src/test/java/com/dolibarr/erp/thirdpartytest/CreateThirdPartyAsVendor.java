package com.dolibarr.erp.thirdpartytest;

import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

import com.dolibarr.erp.generic.fileutility.ExcelUtility;
import com.dolibarr.erp.generic.fileutility.FileUtility;
import com.dolibarr.erp.generic.pomclass.HomePage;
import com.dolibarr.erp.generic.pomclass.LoginPage;
import com.dolibarr.erp.generic.pomclass.NewThirdPartyPage;
import com.dolibarr.erp.generic.pomclass.ThirdPartyPage;
import com.dolibarr.erp.generic.webdriverutility.JavaUtility;

public class CreateThirdPartyAsVendor {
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
		
//		driver.findElement(By.id("username")).sendKeys(UserName);
//		driver.findElement(By.id("password")).sendKeys(Password);
//		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		LoginPage lp = new LoginPage(driver);
//		lp.getLoginId().sendKeys("Admin");
//		lp.getPassword().sendKeys("admin123");
//		lp.getLoginbtn().click();
		lp.loginToApp(UserName, Password);

//		driver.findElement(By.id("mainmenua_companies")).click();
		HomePage hp = new HomePage(driver);
		hp.getThirdPartyModule().click();
		
//        driver.findElement(By.linkText("New Third Party")).click();
		ThirdPartyPage tp= new ThirdPartyPage(driver);
		tp.getNewThirdParty().click();
		
//        driver.findElement(By.id("name")).sendKeys(companyName);
//        Select sProspect = new Select(driver.findElement(By.id("customerprospect")));
//        sProspect.selectByVisibleText("Not prospect, nor customer");
//        
//        Select sVendor = new Select(driver.findElement(By.id("fournisseur")));
//        sVendor.selectByVisibleText("Yes");
//        
//        driver.findElement(By.name("save")).click();
		NewThirdPartyPage ntp = new NewThirdPartyPage(driver);
		ntp.getNameTextfield().sendKeys(companyName);
		ntp.selectProspect("Not prospect, nor customer");
		ntp.selectVendor("Yes");
		ntp.getSaveBtn().click();
		
        String title = driver.getTitle();
//		String actText = driver.findElement(By.xpath("//div[contains(text(),'Ren_')]")).getText();
//        System.out.println(actText);
        System.out.println(title);

        if(title.contains(companyName)){
        	   System.out.println(companyName + " Th     ird party created. : Test Pass");
        }else {
        	   System.out.println("Test Fail");
        }
	} 
}
