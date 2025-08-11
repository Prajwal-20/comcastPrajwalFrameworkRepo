package com.comcast.crm.lead;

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
import org.openqa.selenium.support.ui.Select;

import com.comcast.crm.generic.fileUtility.ExcelUtility;
import com.comcast.crm.generic.fileUtility.FileUtility;
import com.comcast.crm.generic.webdriverUtility.JavaUtility;
import com.comcast.crm.generic.webdriverUtility.WebDriverUtility;
import com.comcast.crm.objectrepositoryutility.LoginPage;

public class CreateLeadTest {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub

		FileUtility futil = new FileUtility();
		ExcelUtility eutil = new ExcelUtility();
		JavaUtility jutil = new JavaUtility();
		WebDriverUtility wutil = new WebDriverUtility();
		
		String Browser =futil.getDataFromPropertiesFile("browser");
		String URL =futil.getDataFromPropertiesFile("url");
		String UN = futil.getDataFromPropertiesFile("username");
		String PWD = futil.getDataFromPropertiesFile("Password");
		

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
		String fName = eutil.getDataFromExcel("Lead", 1, 2)+r;
		System.out.println(fName);
		String lastName = eutil.getDataFromExcel("Lead", 1, 3)+r;
		String cName = eutil.getDataFromExcel("Lead", 1, 4)+r;
		

		// url
		driver.get(URL);
		
		//maximize
		wutil.WindowMax(driver);
		//implicitwait
		wutil.waitForPageToLoad(driver);
		
		//login using pom
		LoginPage lp = new LoginPage(driver);
		lp.loginToApp(URL,UN, PWD);
//		driver.findElement(By.name("user_name")).sendKeys(UN);
//		driver.findElement(By.name("user_password")).sendKeys(PWD);
//		driver.findElement(By.id("submitButton")).click();
		
		//navigate to leads
		driver.findElement(By.linkText("Leads")).click();
		driver.findElement(By.xpath("//img[@title='Create Lead...']")).click();
		
		driver.findElement(By.xpath("//input[@name='lastname']")).sendKeys(lastName);
		driver.findElement(By.xpath("//input[@name='company']")).sendKeys(cName);
		
		WebElement leaddropdown = driver.findElement(By.xpath("//select[@name='leadsource']"));
		wutil.select(leaddropdown, "Cold Call");
		
		//save
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		
		String actualLastName = driver.findElement(By.id("dtlview_Last Name")).getText();
		if(actualLastName.equals(lastName)) {
			System.out.println(lastName+" is added successfully");
		}else {
			System.out.println("failed to add last name");
		}
		
		//validating company
		String actCompany = driver.findElement(By.id("dtlview_Company")).getText();
		if(actCompany.equals(cName)) {
			System.out.println(cName+" added successfully");
			
		}else {
			System.out.println("failed to add company");
		}
		
		//logout
		WebElement logIcon = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
		wutil.moveToElement(driver, logIcon);
		driver.findElement(By.linkText("Sign Out")).click();
		
	}

}
