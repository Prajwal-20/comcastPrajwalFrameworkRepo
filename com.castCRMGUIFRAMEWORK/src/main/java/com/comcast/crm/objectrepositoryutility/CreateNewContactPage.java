package com.comcast.crm.objectrepositoryutility;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverUtility.JavaUtility;

public class CreateNewContactPage {

	WebDriver driver;
	
	public CreateNewContactPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name = "lastname")
	private WebElement lNameTxt;
	
	@FindBy(xpath = "//input[@name='account_name']/following-sibling::img")
	private WebElement orgImg;
	
	@FindBy(name = "search_text")
	private WebElement searchTxt;
	
	@FindBy(name = "search")
	private WebElement searchBtn;
	
	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement save;

	@FindBy(name = "support_start_date")
	private WebElement startTxt;
	
	@FindBy(name = "support_end_date")
	private WebElement endTxt;
	
	
	
	

	public WebElement getlNameTxt() {
		return lNameTxt;
	}

	public WebElement getOrgImg() {
		return orgImg;
	}

	public WebElement getSearchTxt() {
		return searchTxt;
	}

	public WebElement getSearchBtn() {
		return searchBtn;
	}

	public WebElement getSave() {
		return save;
	}

	public WebElement getStartTxt() {
		return startTxt;
	}

	public WebElement getEndTxt() {
		return endTxt;
	}
	

	public void addContactWithOrg(String orgName) {
		String parentWindow = driver.getWindowHandle();
		orgImg.click();
			// switch to child window to add org
		Set<String> allWin = driver.getWindowHandles();
		allWin.remove(parentWindow);
		for (String currWIn : allWin) {
			driver.switchTo().window(currWIn);
			searchTxt.sendKeys(orgName);
			searchBtn.click();
			driver.findElement(By.linkText(orgName)).click();
		}
		driver.switchTo().window(parentWindow);
	}
	
	public void createContactWithLname(String lastName) {
		lNameTxt.sendKeys(lastName);
	}
	
}
