package com.comcast.crm.contact;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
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

public class CreateContactWithSystemDate {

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
		String lastName = eutil.getDataFromExcel("Contact", 4, 3);
		
		//enter url
		driver.get(URL);
		
		//maximize
		wutil.WindowMax(driver);
		
		//wait
		wutil.waitForPageToLoad(driver);
		
		//login
		LoginPage lp = new LoginPage(driver);
		lp.loginToApp(URL,UN, PWD);
//		driver.findElement(By.name("user_name")).sendKeys(UN);
//		driver.findElement(By.name("user_password")).sendKeys(PWD);
//		driver.findElement(By.id("submitButton")).click();
		
		//navigate to contacts page
		driver.findElement(By.linkText("Contacts")).click();
		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
		
		//enter lastname or contact name
		WebElement lNameTxt=driver.findElement(By.xpath("//input[@name='lastname']"));
		lNameTxt.sendKeys(lastName);
		
		//select systemdate
		String startDate = jutil.getSystemDateYYYYMMDD();
		
		//reqdate
		String endDate = jutil.getRequiredDateYYYYMMDD(30);
		
		WebElement startText=driver.findElement(By.xpath("//input[@name='support_start_date']"));
		startText.clear();
		startText.sendKeys(startDate);
		
		
	    WebElement endText = driver.findElement(By.xpath("//input[@name='support_end_date']"));
	    endText.clear();
	    endText.sendKeys(endDate);
		
	    
	    driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
	    
	    //validate start and end date
	    String actStartDate = driver.findElement(By.id("dtlview_Support Start Date")).getText();
	    System.out.println(actStartDate);
	    if(actStartDate.equals(startDate)) {
	    	System.out.println(startDate+" added successfully");
	    }else {
	    	System.out.println("failed to add start date");
	    }
	    
	    String actEndDate = driver.findElement(By.id("dtlview_Support End Date")).getText();
	    System.out.println(actEndDate);
	    if(actEndDate.equals(endDate)) {
	    	System.out.println(endDate+" added successfully");
	    	
	    }else {
	    	System.out.println("failed to select endDate");
	    }
	   
	    WebElement logIcon = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
	    wutil.moveToElement(driver, logIcon);
		driver.findElement(By.linkText("Sign Out")).click();
	}

}
