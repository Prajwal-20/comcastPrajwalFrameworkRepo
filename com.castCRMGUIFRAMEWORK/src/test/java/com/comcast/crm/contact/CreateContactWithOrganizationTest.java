package com.comcast.crm.contact;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import com.comcast.crm.generic.fileUtility.ExcelUtility;
import com.comcast.crm.generic.fileUtility.FileUtility;
import com.comcast.crm.generic.webdriverUtility.JavaUtility;
import com.comcast.crm.generic.webdriverUtility.WebDriverUtility;
import com.comcast.crm.objectrepositoryutility.LoginPage;

public class CreateContactWithOrganizationTest {

	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException {
		// TODO Auto-generated method stub

		FileUtility futil = new FileUtility();
		ExcelUtility eutil = new ExcelUtility();
		JavaUtility jutil = new JavaUtility();
		WebDriverUtility wutil = new WebDriverUtility();
		
		String Browser = futil.getDataFromPropertiesFile("browser");
		String URL =  futil.getDataFromPropertiesFile("url");
		String UN =  futil.getDataFromPropertiesFile("username");
		String PWD =  futil.getDataFromPropertiesFile("Password");

		WebDriver driver = null;
		if (Browser.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (Browser.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (Browser.equals("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new ChromeDriver();
		}
		
		// generating random number
		int r = jutil.getRandomNumber();

		// read data from excel
		String orgName = eutil.getDataFromExcel("Contact", 7, 2)+r;
		System.out.println(orgName);
		String lastName = eutil.getDataFromExcel("Contact", 4, 3)+r;
		

		// login
		driver.get(URL);
		
		//wait
		wutil.waitForPageToLoad(driver);
		
		//login
		LoginPage lp = new LoginPage(driver);
		lp.loginToApp(URL, UN, PWD);
//		driver.findElement(By.name("user_name")).sendKeys(UN);
//		driver.findElement(By.name("user_password")).sendKeys(PWD);
//		driver.findElement(By.id("submitButton")).click();

		// create organization
		driver.findElement(By.linkText("Organizations")).click();
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();

		WebElement orgTxt = driver.findElement(By.name("accountname"));
		orgTxt.sendKeys(orgName);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		Thread.sleep(2000);
		
		// navigate to contacts page)
		driver.findElement(By.linkText("Contacts")).click();
		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
		WebElement lNameText = driver.findElement(By.xpath("//input[@name='lastname']"));
		lNameText.sendKeys(lastName);
		
	//	String parentWindow = driver.getWindowHandle();
		//contact "+" button
		driver.findElement(By.xpath("//input[@name='account_name']/following-sibling::img")).click();
		
		//switch to child window
		wutil.switchToWindow(driver,"Accounts&action");	
		 driver.findElement(By.id("search_txt")).sendKeys(orgName);
		 driver.findElement(By.xpath("//input[@name='search']")).click();
		 driver.findElement(By.xpath("//a[text()='"+orgName+"']")).click();
		 
		 //switch to parent window
		 wutil.switchToWindow(driver,"Contacts - vtiger CRM 5");
	//	driver.switchTo().window(parentWindow);
		 
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		
		//lastname validation
		String actLastName = driver.findElement(By.id("dtlview_Last Name")).getText();	
		if(actLastName.equals(lastName)) {
			System.out.println(lastName+" is added successfully");
		}else {
			System.out.println("failed to add lastname");
		}
		//org validation
		String actOrg=driver.findElement(By.xpath("(//a[text()='"+orgName+"'])[2]")).getText();
		if(actOrg.equals(orgName)) {
			System.out.println(actOrg+" is created with contact");
		}else {
			System.out.println("failed to create org with contact");
		}
		
		//logout
		 WebElement logIcon = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
		    wutil.moveToElement(driver, logIcon);
			driver.findElement(By.linkText("Sign Out")).click();
	}
	
}
