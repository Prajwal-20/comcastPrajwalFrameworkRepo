package com.comcast.crm.testNgScripts;

import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.comcast.crm.baseclassutility.BaseClass;
import com.comcast.crm.objectrepositoryutility.ContactInfoPage;
import com.comcast.crm.objectrepositoryutility.ContactPage;
import com.comcast.crm.objectrepositoryutility.CreateNewContactPage;
import com.comcast.crm.objectrepositoryutility.CreateNewOrganizationPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.OrganizationPage;

public class CreateContactWithOrganization extends BaseClass{

	
		@Test
		public void createContactWithOrgTest() throws Throwable, IOException {

			// generating random number
			int r = jutil.getRandomNumber();

			// read data from excel
			String orgName = eutil.getDataFromExcel("Contact", 7, 2) + r;
			System.out.println(orgName);
			String lastName = eutil.getDataFromExcel("Contact", 4, 3);
			System.out.println(lastName);

			// navigate to organization page
			HomePage hp = new HomePage(driver);
			hp.getOrgLink().click();

			// click on create new organization
			OrganizationPage op = new OrganizationPage(driver);
			op.getCreateNewOrgBtn().click();

			// enter details on create new organization page
			CreateNewOrganizationPage cnop = new CreateNewOrganizationPage(driver);
			cnop.getAccountnameEdt().sendKeys(orgName);
			cnop.getSaveBtn().click();

			Thread.sleep(3000);
			
			driver.navigate().refresh();
			// navigate to contacts page)
			// driver.findElement(By.linkText("Contacts")).click();
			hp.getContactLink().click();

			ContactPage cp = new ContactPage(driver);
			cp.getNewContactBtn().click();

			// switch window
			CreateNewContactPage cncp = new CreateNewContactPage(driver);
			cncp.createContactWithLname(lastName);
			// cncp.addContactWithOrg(orgName);

			cncp.getOrgImg().click();
			wutil.switchToWindow(driver, "Accounts&action");
			cncp.getSearchTxt().sendKeys(orgName);
			cncp.getSearchBtn().click();
			driver.findElement(By.xpath("//a[text()='" + orgName + "']")).click();
			wutil.switchToWindowUrl(driver, "Contacts&action");

			// save
			cncp.getSave().click();

			// lastname validation
			ContactInfoPage cip = new ContactInfoPage(driver);
			cip.getHeaderMsg().getText();
			String actLastName = cip.getHeaderMsg().getText();
			
			Assert.assertTrue(actLastName.contains(lastName));
				System.out.println(lastName + " contact is added successfully");
				Thread.sleep(4000);
			}
	}

