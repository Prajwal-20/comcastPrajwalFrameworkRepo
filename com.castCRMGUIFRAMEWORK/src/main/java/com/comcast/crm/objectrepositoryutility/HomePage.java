package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverUtility.WebDriverUtility;

public class HomePage {

	WebDriver driver;
	public HomePage(WebDriver driver) {
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText = "Organizations")
	private WebElement orgLink;
	
	@FindBy(linkText = "Contacts")
	private WebElement contactLink;
	
	@FindBy(linkText = "Opportunities")
	private WebElement oppertunitiesLink;
	
	@FindBy(linkText = "Products")
	private WebElement productLink;
	
	@FindBy(linkText = "More")
	private WebElement moreLink;
	
	@FindBy(linkText = "Campaigns")
	private WebElement campaignLink;
	
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement signoutImg;
	
	@FindBy(linkText = "Sign Out")
	private WebElement signOutBtn;
	
	
	public WebElement getOrgLink() {
		return orgLink;
	}
	

	public WebElement getContactLink() {
		return contactLink;
	}


	public WebElement getOppertunitiesLink() {
		return oppertunitiesLink;
	}

	public WebElement getProductLink() {
		return productLink;
	}

	public WebElement getMoreLink() {
		return moreLink;
	}

	public WebElement getCampaignLink() {
		return campaignLink;
	}

	public WebElement getSignoutImg() {
		return signoutImg;
	}
	
	
	public WebElement getSignOutBtn() {
		return signOutBtn;
	}

	public void logout(WebDriverUtility wu, WebDriver driver) throws InterruptedException {
//		wu.moveToElement(driver, signoutImg);
//		signoutImg.click();
		wu.moveToElement(driver, signoutImg);
		signOutBtn.click();
	}
	
	public void clickOnContacts()
	{
		contactLink.click();
	}
	
	
}
