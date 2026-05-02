package com.dolibarr.erp.thirdPartywithBaseConfig;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.dolibarr.erp.generic.fileutility.ExcelUtility;
import com.dolibarr.erp.generic.fileutility.FileUtility;
import com.dolibarr.erp.generic.pomclass.HomePage;
import com.dolibarr.erp.generic.pomclass.LoginPage;
import com.dolibarr.erp.generic.pomclass.NewThirdPartyPage;
import com.dolibarr.erp.generic.pomclass.ThirdPartyPage;
import com.dolibarr.erp.generic.webdriverutility.JavaUtility;
import com.dolibarr.erp.genericBaseConfig.BaseClass;

public class CreateThirdPartyAsCustomer extends BaseClass{
	@Test(groups = "moduletp")
	public void createThirdPartyAsCustomer() throws IOException {
		// generate random num
		int randomNum = ju.getRandomNum(1000);

		String companyName = eu.getDataFromExcel("thirdparty", 1, 2) + randomNum;
		System.out.println(companyName);

		HomePage hp = new HomePage(driver);
		hp.getThirdPartyModule().click();

		ThirdPartyPage tp = new ThirdPartyPage(driver);
		tp.getNewThirdParty().click();

		NewThirdPartyPage ntp = new NewThirdPartyPage(driver);
		ntp.getNameTextfield().sendKeys(companyName);

		ntp.selectProspect("Customer");
		ntp.selectVendor("No");
		ntp.getSaveBtn().click();

		String title = driver.getTitle();

		System.out.println(title);

//		if (title.contains(companyName)) {
//			System.out.println(companyName + " Third party created. : Test Pass");
//		} else {
//			System.out.println("Test Fail");
//		}
		boolean status = title.contains(companyName);
		Assert.assertTrue(status);
		System.out.println(companyName + " Third party created. : Test Pass");

	}

	@Test
	public void createThirdPartyAsVendor() throws IOException {
		// generate random num
		int randomNum = ju.getRandomNum(1000);

		String companyName = eu.getDataFromExcel("thirdparty", 1, 2) + randomNum;
		System.out.println(companyName);

		HomePage hp = new HomePage(driver);
		hp.getThirdPartyModule().click();

		ThirdPartyPage tp = new ThirdPartyPage(driver);
		tp.getNewThirdParty().click();

		NewThirdPartyPage ntp = new NewThirdPartyPage(driver);
		ntp.getNameTextfield().sendKeys(companyName);
		ntp.selectProspect("Not prospect, nor customer");
		ntp.selectVendor("Yes");
		ntp.getSaveBtn().click();

		String title = driver.getTitle();
		System.out.println(title);

//		if (title.contains(companyName)) {
//			System.out.println(companyName + " Third party created. : Test Pass");
//		} else {
//			System.out.println("Test Fail");
//		}
		boolean status =title.contains(companyName);
		Assert.assertTrue(status);
		System.out.println(companyName + " Third party created. : Test Pass");

	}

}
