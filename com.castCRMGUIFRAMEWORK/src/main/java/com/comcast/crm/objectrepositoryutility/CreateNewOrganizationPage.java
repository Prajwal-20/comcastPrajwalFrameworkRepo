package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CreateNewOrganizationPage {

		WebDriver driver;
		public CreateNewOrganizationPage(WebDriver driver) {
			this.driver = driver;
			PageFactory.initElements(driver, this);
		}
		
		@FindBy(name = "accountname")
		private WebElement accountnameEdt;
		
		@FindBy(xpath = "//input[@title='Save [Alt+S]']")
		private WebElement saveBtn;
		
		@FindBy(name = "industry")
		private WebElement indDD;
		
		@FindBy(name = "accounttype")
		private WebElement typeDD;
		
		@FindBy(id = "phone")
		private WebElement phnText;
		
		

		public WebElement getAccountnameEdt() {
			return accountnameEdt;
		}

		
		public WebElement getSaveBtn() {
			return saveBtn;
		}
		


		public WebElement getIndDD() {
			return indDD;
		}


		public WebElement getTypeDD() {
			return typeDD;
		}

		

		public WebElement getPhnText() {
			return phnText;
		}


		public void createOrg(String orgName) {
			accountnameEdt.sendKeys(orgName);
			saveBtn.click();
		}
		
		public void createorgWithInd(String orgName,String industryType) {
			
			accountnameEdt.sendKeys(orgName);
			indDD.click();
			Select sel = new Select(indDD);
			sel.selectByValue(industryType);
			saveBtn.click();
			
		}
		
		public void createOrgWith_TypeAndPhnum(String orgName,String type, String phNumber ) {
			accountnameEdt.sendKeys(orgName);
			phnText.sendKeys(phNumber);
			typeDD.click();
			Select sel = new Select(typeDD);
			sel.selectByValue(type);
			saveBtn.click();
			
		
			
		}
		
	
	}


