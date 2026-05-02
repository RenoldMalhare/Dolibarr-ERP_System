package com.dolibarr.erp.extentReport;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.dolibarr.erp.generic.pomclass.HomePage;
import com.dolibarr.erp.generic.pomclass.NewContactorAddressPage;
import com.dolibarr.erp.generic.pomclass.ThirdPartyPage;
import com.dolibarr.erp.generic.webdriverutility.UtilityClassObject;
import com.dolibarr.erp.genericBaseConfig.BaseClass;

public class CreateContactTest extends BaseClass{
	@Test
	public void createContact() throws IOException {
		UtilityClassObject.getTest().log(Status.INFO,"generate random number");
		
// 	    generate random num
		int randomNum = ju.getRandomNum(1000);

		String labelName = eu.getDataFromExcel("contact", 1, 0) + randomNum;
		UtilityClassObject.getTest().log(Status.INFO,"generate Label name");

		System.out.println(labelName);
        
		HomePage hp = new HomePage(driver);
		hp.getThirdPartyModule().click();
		UtilityClassObject.getTest().log(Status.INFO,"navigated to thirdparty module");


		ThirdPartyPage tp = new ThirdPartyPage(driver);
		tp.getNewContactorAddress().click();
		UtilityClassObject.getTest().log(Status.INFO,"clicked on third party module.");


		NewContactorAddressPage ncap = new NewContactorAddressPage(driver);
		ncap.getNameorLableTextfield().sendKeys(labelName);
		ncap.getAddBtn().click();
		UtilityClassObject.getTest().log(Status.INFO,"New contact  Label name");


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
		System.out.println(labelName + " New Contact created. : Test Pass");
		UtilityClassObject.getTest().log(Status.INFO,"new contact generated");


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

		boolean status =actLabel.contains(labelName) && actJobPosition.contains(jobPosition);
		Assert.assertTrue(status);
		System.out.println(labelName + " with job position " + jobPosition + " is created. : Test Pass");

	}
}
