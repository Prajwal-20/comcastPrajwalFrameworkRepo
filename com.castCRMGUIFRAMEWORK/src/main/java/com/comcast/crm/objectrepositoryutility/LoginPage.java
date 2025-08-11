package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverUtility.WebDriverUtility;

public class LoginPage extends WebDriverUtility{

	WebDriver driver;
	
	//constructor
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name = "user_name")
	private WebElement userTxtField;
	
	@FindBy(name = "user_password")
	private WebElement passwordTxtField;
	
	@FindBy(id = "submitButton")
	private WebElement loginBtn;

	public WebElement getUserTxtField() {
		return userTxtField;
	}

	public WebElement getPasswordTxtField() {
		return passwordTxtField;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}
	
	public void loginToApp(String url,String username, String password) {
		WindowMax(driver);
		waitForPageToLoad(driver);
		driver.get(url);
		userTxtField.sendKeys(username);
		passwordTxtField.sendKeys(password);
		loginBtn.click();
	}
	
}
