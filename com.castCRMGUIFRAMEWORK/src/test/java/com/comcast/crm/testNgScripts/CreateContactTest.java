package com.comcast.crm.testNgScripts;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.io.IOException;


import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.comcast.crm.baseclassutility.BaseClass;
import com.comcast.crm.generic.webdriverUtility.UtilityClassObject;
import com.comcast.crm.objectrepositoryutility.ContactInfoPage;
import com.comcast.crm.objectrepositoryutility.ContactPage;
import com.comcast.crm.objectrepositoryutility.CreateNewContactPage;
import com.comcast.crm.objectrepositoryutility.CreateNewOrganizationPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepositoryutility.OrganizationPage;


@Listeners(com.comcast.crm.listenerutility.ListenerImpClass.class)
public class CreateContactTest extends BaseClass {
	
	
	@Test(groups = { "SmokeTest" })
	public void createContactTest() throws EncryptedDocumentException, IOException, InterruptedException {
		// generating random number
		UtilityClassObject.getTest().log(Status.INFO,"generating random numbers");
		int r = jutil.getRandomNumber();

		// read data from excel
		UtilityClassObject.getTest().log(Status.INFO,"fetching from excel");
		String lastName = eutil.getDataFromExcel("Contact", 1, 3);

		// navigate to contacts page
		UtilityClassObject.getTest().log(Status.INFO,"navigate to contact page");
		HomePage hp = new HomePage(driver);
		hp.getContactLink().click();

		// click on create new contact btn
		UtilityClassObject.getTest().log(Status.INFO,"click on create new contact button");
		ContactPage cp = new ContactPage(driver);
		cp.getNewContactBtn().click();

		// enter details on new contact page
		UtilityClassObject.getTest().log(Status.INFO,"Entering details on contact page");
		CreateNewContactPage cncp = new CreateNewContactPage(driver);
		cncp.getlNameTxt().sendKeys(lastName);

		// save
		UtilityClassObject.getTest().log(Status.INFO,"click on save button");
		cncp.getSave().click();
		ContactInfoPage cip = new ContactInfoPage(driver);
		
		// cip.getHeaderMsg().getText();
		
		UtilityClassObject.getTest().log(Status.INFO,"contact validation");
		String actLName = cip.getHeaderMsg().getText();
		
		Assert.assertTrue("".contains(lastName));
		System.out.println(lastName + "  contact added successfully");
		Thread.sleep(2000);

	}

	@Test(groups = { "RegressionTest" })
	public void createContactWithOrgTest() throws Throwable, IOException {

		// generating random number
		UtilityClassObject.getTest().log(Status.INFO,"generating random numbers");
		int r = jutil.getRandomNumber();

		// read data from excel
		UtilityClassObject.getTest().log(Status.INFO,"fetching from excel");
		String orgName = eutil.getDataFromExcel("Contact", 7, 2) + r;
		System.out.println(orgName);
		String lastName = eutil.getDataFromExcel("Contact", 4, 3);
		System.out.println(lastName);

		// navigate to organization page
		UtilityClassObject.getTest().log(Status.INFO,"navigate to organization page");
		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();

		// click on create new organization
		UtilityClassObject.getTest().log(Status.INFO,"click on create organization page");
		OrganizationPage op = new OrganizationPage(driver);
		op.getCreateNewOrgBtn().click();

		// enter details on create new organization page
		UtilityClassObject.getTest().log(Status.INFO,"enter details on create new organization page");
		CreateNewOrganizationPage cnop = new CreateNewOrganizationPage(driver);
		cnop.getAccountnameEdt().sendKeys(orgName);
		cnop.getSaveBtn().click();
		
		//org validation in org info page
		OrganizationInfoPage oip = new OrganizationInfoPage(driver);
		String actorgName = oip.getHeadermsg().getText();
		Assert.assertTrue(actorgName.contains(orgName));
		

//		Thread.sleep(3000);
		driver.navigate().refresh();
		// navigate to contacts page)
		// driver.findElement(By.linkText("Contacts")).click();
		UtilityClassObject.getTest().log(Status.INFO,"navigate to contacts page");
		hp.clickOnContacts();

		ContactPage cp = new ContactPage(driver);
		cp.getNewContactBtn().click();

		// switch window
		
		CreateNewContactPage cncp = new CreateNewContactPage(driver);
		cncp.createContactWithLname(lastName);
		// cncp.addContactWithOrg(orgName);

		cncp.getOrgImg().click();
		UtilityClassObject.getTest().log(Status.INFO,"switching to child window");
		wutil.switchToWindow(driver, "Accounts&action");
		cncp.getSearchTxt().sendKeys(orgName);
		cncp.getSearchBtn().click();
		driver.findElement(By.xpath("//a[text()='" + orgName + "']")).click();
		
		UtilityClassObject.getTest().log(Status.INFO,"switching to parent window");
		wutil.switchToWindowUrl(driver, "Contacts&action");

		// save
		UtilityClassObject.getTest().log(Status.INFO,"click on save button");
		cncp.getSave().click();

		// lastname validation
		UtilityClassObject.getTest().log(Status.INFO,"contact validation");
		ContactInfoPage cip = new ContactInfoPage(driver);
		cip.getHeaderMsg().getText();
		String actLastName = cip.getHeaderMsg().getText();
		
		Assert.assertTrue(actLastName.contains(lastName));
			System.out.println(lastName + " contact is added successfully");
			Thread.sleep(4000);
		}
	
		// org validation
//		String actOrg = driver.findElement(By.xpath("(//a[text()='" + orgName + "'])[2]")).getText();
//		if (actOrg.equals(orgName)) {
//			System.out.println(actOrg + " is created with contact");
//		} else {
//			System.out.println("failed to create org with contact");
//		}
	

	@Test(groups = { "SmokeTest", "RegressionTest" })
	public void createContactWithSystemDateTest() throws Throwable, IOException {

		
		// generating random number
		UtilityClassObject.getTest().log(Status.INFO,"generate random numbers");
		int r = jutil.getRandomNumber();

		// read data from excel
		UtilityClassObject.getTest().log(Status.INFO,"fetching from excel");
		String lastName = eutil.getDataFromExcel("Contact", 4, 3);

		// navigate to contacts page
		UtilityClassObject.getTest().log(Status.INFO,"navigate to contact page");
		HomePage hp = new HomePage(driver);
		hp.getContactLink().click();
		// click on new contact btn
		UtilityClassObject.getTest().log(Status.INFO,"click on new contact button");
		ContactPage cp = new ContactPage(driver);
		cp.getNewContactBtn().click();

		// enter lastname or contact name
		CreateNewContactPage cncp = new CreateNewContactPage(driver);
		cncp.createContactWithLname(lastName);

		// select systemdate
		String startDate = jutil.getSystemDateYYYYMMDD();
		// reqdate
		String endDate = jutil.getRequiredDateYYYYMMDD(30);
		
		UtilityClassObject.getTest().log(Status.INFO,"selecting required and end date");

		cncp.getStartTxt().clear();
		cncp.getStartTxt().sendKeys(startDate);

		cncp.getEndTxt().clear();
		cncp.getEndTxt().sendKeys(endDate);

		// save
		cncp.getSave().click();

	//	Thread.sleep(4000);

		// validate start and end date
		UtilityClassObject.getTest().log(Status.INFO,"validation of system date");
		ContactInfoPage cip = new ContactInfoPage(driver);
		String actStartDate = cip.getActStartDate().getText();
		Assert.assertEquals(actStartDate, startDate);
		
		
			System.out.println(startDate + " added successfully");
	

		String actEndDate = cip.getActEndDate().getText();
		Assert.assertEquals(actEndDate, endDate);;
		//System.out.println(actEndDate);
		
			System.out.println(endDate + " added successfully");
		

			Thread.sleep(2000);
	}

}
