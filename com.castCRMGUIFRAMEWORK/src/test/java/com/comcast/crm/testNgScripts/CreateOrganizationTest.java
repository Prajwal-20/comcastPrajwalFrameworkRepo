package com.comcast.crm.testNgScripts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.comcast.crm.baseclassutility.BaseClass;
import com.comcast.crm.objectrepositoryutility.CreateNewOrganizationPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepositoryutility.OrganizationPage;

public class CreateOrganizationTest extends BaseClass{
	@Test(groups = {"SmokeTest"})
	public void createOrgTest() throws Throwable, IOException {
		
		//generate random number
		int r = jutil.getRandomNumber();
		
		//fetching from excel
		String orgName = eutil.getDataFromExcel("Org",1, 2)+r;
		
		//click on org link
		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();
		
		//click on new org button
		OrganizationPage op = new OrganizationPage(driver);
		op.getCreateNewOrgBtn().click();
		
		//enter mandatory details
		CreateNewOrganizationPage cnop= new CreateNewOrganizationPage(driver);
		cnop.createOrg(orgName);
		
		OrganizationInfoPage oip = new OrganizationInfoPage(driver);
	
		String actorgname = oip.getHeadermsg().getText();
		if(actorgname.contains(orgName)) {
			System.out.println(orgName+" created successfully");
		}else {
			System.out.println("failed to create org");
			
			Thread.sleep(2000);
		}
		
	}
	
	@Test(groups = {"RegressionTest"})
	public void createOrgWithIndustryTest() throws Throwable, IOException {
		//generate random number
		int r = jutil.getRandomNumber();
		//fetching from excel
				String orgName = eutil.getDataFromExcel("Org",4, 2)+r;
				String industryType = eutil.getDataFromExcel("Org",4, 3);
				
				//navigate to orgpage
				HomePage hp = new HomePage(driver);
				hp.getOrgLink().click();
				
				//click on neworg button
				OrganizationPage op = new OrganizationPage(driver);
				op.getCreateNewOrgBtn().click();
				
				//enter all details
				CreateNewOrganizationPage cnop= new CreateNewOrganizationPage(driver);
				cnop.createorgWithInd(orgName, industryType);
				
				OrganizationInfoPage oip = new OrganizationInfoPage(driver);
				String actorgname = oip.getHeadermsg().getText();
				if(actorgname.contains(orgName)) {
					System.out.println(orgName+" created successfully");
				}else {
					System.out.println("failed to create org");
				}
				
				
				String actIndustry = oip.getActIndustry().getText();
				if(actIndustry.equals(industryType)) {
					System.out.println(industryType+" is created successfully");
				}else {
					System.out.println("failed to add industry");
					Thread.sleep(2000);
				}
				
		
	}
	
	@Test(groups = {"SmokeTest","RegressionTest"})
	public void createOrgWithPhoneNumber() throws Throwable, IOException {
		
		int r = jutil.getRandomNumber();
		
		String orgName = eutil.getDataFromExcel("Org",7, 2)+r;
		String Type = eutil.getDataFromExcel("Org",7, 3);
		String phNumber = eutil.getDataFromExcel("Org", 7, 4);
		System.out.println(phNumber);
		
		//navigate to org page
		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();
		
		//click on new org btn
		OrganizationPage op = new OrganizationPage(driver);
		op.getCreateNewOrgBtn().click();
		
		//enter all details
		CreateNewOrganizationPage cnop= new CreateNewOrganizationPage(driver);
		cnop.createOrgWith_TypeAndPhnum(orgName, Type, phNumber);
		
		//validation
		OrganizationInfoPage oip = new OrganizationInfoPage(driver);
		String actphNum = oip.getActPhnum().getText();
		if(actphNum.trim().equals(phNumber)) {
			System.out.println(phNumber+" added successfully");
		}else {
			System.out.println("failed to add phn number");
			Thread.sleep(2000);
		}
		
		
	}

}
