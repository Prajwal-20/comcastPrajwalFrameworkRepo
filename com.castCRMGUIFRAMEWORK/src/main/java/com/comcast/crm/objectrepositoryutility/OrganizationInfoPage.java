package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationInfoPage {

	WebDriver driver;
	
	public OrganizationInfoPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(className = "dvHeaderText")
	private WebElement headermsg;
	
	@FindBy(id = "dtlview_Industry")
	private WebElement actIndustry;
	
	@FindBy(id = "mouseArea_Phone")
	private WebElement actPhnum;
	
	
	
	public WebElement getActPhnum() {
		return actPhnum;
	}

	public WebElement getActIndustry() {
		return actIndustry;
	}

	public WebElement getHeadermsg() {
		return headermsg;
	}
	
	
	
	
}
