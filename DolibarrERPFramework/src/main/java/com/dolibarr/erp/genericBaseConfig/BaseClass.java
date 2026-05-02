package com.dolibarr.erp.genericBaseConfig;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.dolibarr.erp.generic.databaseutility.DatabaseUtility;
import com.dolibarr.erp.generic.fileutility.ExcelUtility;
import com.dolibarr.erp.generic.fileutility.FileUtility;
import com.dolibarr.erp.generic.pomclass.HomePage;
import com.dolibarr.erp.generic.pomclass.LoginPage;
import com.dolibarr.erp.generic.webdriverutility.JavaUtility;
import com.dolibarr.erp.generic.webdriverutility.UtilityClassObject;
import com.dolibarr.erp.generic.webdriverutility.WebdriverUtility;

public class BaseClass {
	// create object of utility file
	DatabaseUtility du = new DatabaseUtility();
	public FileUtility fu = new FileUtility();
	public ExcelUtility eu = new ExcelUtility();
	public JavaUtility ju = new JavaUtility();
	public WebdriverUtility wu = new WebdriverUtility();
	public WebDriver driver;
	public static WebDriver sdriver;
    
	@BeforeSuite(groups = "moduletp")
	public void configBS() {
		du.getDbconnection("jdbc:oracle:thin:@localhost:1521:orcl", "scott", "tiger");
		System.out.println("Connect To DB.");

	}
    
	@Parameters("Browser")
	@BeforeClass(groups = "moduletp")
//	public void configBC(String browser) throws IOException {       //used inlanching browser of your choiceusing
//		String Browser = browser;
	public void configBC() throws IOException {
			String Browser =fu.getDataFromPropertiesFile("browser");

		if (Browser.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (Browser.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (Browser.equals("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new ChromeDriver();
		}
		sdriver = driver;
		System.out.println("Launch Browser");
		UtilityClassObject.setDriver(driver);
	}

	@BeforeMethod(groups = "moduletp")
	public void configBM() throws IOException {
		String Url = fu.getDataFromPropertiesFile("url");
		String UserName = fu.getDataFromPropertiesFile("username");
		String Password = fu.getDataFromPropertiesFile("password");

		WebdriverUtility wu = new WebdriverUtility();
		wu.navigateToUrl(driver, Url);
		wu.maximizeWebpage(driver);
		wu.waitForPageToLoad(driver);
		LoginPage lp = new LoginPage(driver);

		lp.loginToApp(UserName, Password);
		System.out.println("Login completed.");
	}

	@AfterMethod(groups = "moduletp")
	public void configAM() {
		HomePage hp = new HomePage(driver);
		hp.logout().click();
		System.out.println("Logout completed");
	}

	@AfterClass(groups = "moduletp")
	public void configAC() {
		driver.quit();
		System.out.println("Close Browser");
	}

	@AfterSuite(groups = "moduletp")
	public void configAS() {
		du.closeDbconnection();
		System.out.println("Disconneted form db.");
		
	}
}
