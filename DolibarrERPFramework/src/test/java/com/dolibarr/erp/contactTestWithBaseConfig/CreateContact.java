package com.dolibarr.erp.contactTestWithBaseConfig;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.junit.experimental.theories.suppliers.TestedOn;
import org.openqa.selenium.By;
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
import com.dolibarr.erp.generic.pomclass.NewContactorAddressPage;
import com.dolibarr.erp.generic.pomclass.ThirdPartyPage;
import com.dolibarr.erp.generic.webdriverutility.JavaUtility;
import com.dolibarr.erp.genericBaseConfig.BaseClass;

public class CreateContact extends BaseClass{
	@Test
	public void createContact() throws IOException {
// 	    generate random num
		int randomNum = ju.getRandomNum(1000);

		String labelName = eu.getDataFromExcel("contact", 1, 0) + randomNum;
		System.out.println(labelName);

		HomePage hp = new HomePage(driver);
		hp.getThirdPartyModule().click();

		ThirdPartyPage tp = new ThirdPartyPage(driver);
		tp.getNewContactorAddress().click();

		NewContactorAddressPage ncap = new NewContactorAddressPage(driver);
		ncap.getNameorLableTextfield().sendKeys(labelName);
		ncap.getAddBtn().click();

		String xp = "//span[@title='Download VCard']//ancestor::div[contains(text(),'" + labelName + "')]";
		String actLabel = driver.findElement(By.xpath(xp)).getText();

		System.out.println(actLabel);
//
//		if (actLabel.contains(labelName)) {
//			System.out.println(labelName + " New Contact created. : Test Pass");
//		} else {
//			System.out.println("Test Fail");
//		}
		boolean status = actLabel.contains(labelName);
		Assert.assertTrue(status);
		System.out.println(labelName + "  New Contact created. : Test Pass");

	}

	@Test(groups = "moduletp")
	public void createContactwithJob() throws EncryptedDocumentException, IOException {

		// generate random num
		int randomNum = ju.getRandomNum(1000);

		String labelName = eu.getDataFromExcel("contact", 1, 0) + randomNum;
		String jobPosition = eu.getDataFromExcel("contact", 1, 1);
		System.out.println(labelName);
		System.out.println(jobPosition);

		HomePage hp = new HomePage(driver);
		hp.getThirdPartyModule().click();

		ThirdPartyPage tp = new ThirdPartyPage(driver);
		tp.getNewContactorAddress().click();

		NewContactorAddressPage ncap = new NewContactorAddressPage(driver);
		ncap.getNameorLableTextfield().sendKeys(labelName);
		ncap.getJobPositionTextfield().sendKeys(jobPosition);
		ncap.getAddBtn().click();

		String jpXp = "//td[contains(text(), '" + jobPosition + "')]";
		String xp = "//span[@title='Download VCard']//ancestor::div[contains(text(),'" + labelName + "')]";
		String actLabel = driver.findElement(By.xpath(xp)).getText();
		String actJobPosition = driver.findElement(By.xpath(jpXp)).getText();
		System.out.println(actLabel);
		System.out.println(actJobPosition);

//		if (actLabel.contains(labelName) && actJobPosition.contains(jobPosition)) {
//			System.out.println(labelName + " with job position " + jobPosition + " is created. : Test Pass");
//		} else {
//			System.out.println("Test Fail");
//		}
		boolean status =actLabel.contains(labelName) && actJobPosition.contains(jobPosition);
		Assert.assertTrue(status);
		System.out.println(labelName + " with job position " + jobPosition + " is created. : Test Pass");

	}
}
