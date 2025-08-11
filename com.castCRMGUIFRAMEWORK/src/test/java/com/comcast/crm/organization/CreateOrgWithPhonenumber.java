package com.comcast.crm.organization;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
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

public class CreateOrgWithPhonenumber {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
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
		
		//generating random number
		int r = jutil.getRandomNumber();
		
		//read data from excel
		String orgName = eutil.getDataFromExcel("Org", 1, 2)+r;
		String phNo = eutil.getDataFromExcel("Org", 7, 4);
		
		
		// url
		driver.get(URL);
		//maximize
		wutil.WindowMax(driver);
		//implicit
		wutil.waitForPageToLoad(driver);
		
		//login using pom
		LoginPage lp = new LoginPage(driver);
		lp.loginToApp(URL,UN, PWD);
//		driver.findElement(By.name("user_name")).sendKeys(UN);
//		driver.findElement(By.name("user_password")).sendKeys(PWD);
//		driver.findElement(By.id("submitButton")).click();

		// create organization
		driver.findElement(By.linkText("Organizations")).click();
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();

		WebElement orgTxt = driver.findElement(By.name("accountname"));
		orgTxt.sendKeys(orgName);
		
		WebElement phnText = driver.findElement(By.id("phone"));
		phnText.sendKeys(phNo);
		
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		
		//validate phno
		String actPhno = driver.findElement(By.id("dtlview_Phone")).getText();;
		//System.out.println();
		if(actPhno.equals(phNo)) {
			System.out.println(phNo+" is added successfully");
		}else {
			System.out.println(phNo+" is failed to add");
		}
			
		WebElement logIcon = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
		wutil.moveToElement(driver, logIcon);
			driver.findElement(By.linkText("Sign Out")).click();
		
	}

}
