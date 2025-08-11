package com.comcast.crm.oppertunities;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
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
import org.openqa.selenium.support.ui.Select;

import com.comcast.crm.generic.fileUtility.ExcelUtility;
import com.comcast.crm.generic.fileUtility.FileUtility;
import com.comcast.crm.generic.webdriverUtility.JavaUtility;
import com.comcast.crm.generic.webdriverUtility.WebDriverUtility;
import com.comcast.crm.objectrepositoryutility.LoginPage;

public class CreateOppertunitiesTest {

	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException {
		// TODO Auto-generated method stub
		//creating objects of generic utility class
		FileUtility futil = new FileUtility();
		ExcelUtility eutil = new ExcelUtility();
		JavaUtility jutil = new JavaUtility();
		WebDriverUtility wutil = new WebDriverUtility();

		// fetching from FileUtility class
		String Browser = futil.getDataFromPropertiesFile("browser");
		String URL = futil.getDataFromPropertiesFile("url");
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

		// read data from excel and accessing from ExcelUtility class
		String opName = eutil.getDataFromExcel("oppertunities", 1, 2) + r;
		System.out.println(opName);
		String relatedTo = eutil.getDataFromExcel("oppertunities", 1, 3) + r;
		String sales_Stage = eutil.getDataFromExcel("oppertunities", 1, 4) ;
		System.out.println("from excel "+sales_Stage);
		String orgName = eutil.getDataFromExcel("oppertunities", 1, 5) + r;
		String expMonth_year = eutil.getDataFromExcel("oppertunities", 1, 6) + r;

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

		// create organization
		driver.findElement(By.linkText("Organizations")).click();
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();

		WebElement orgTxt = driver.findElement(By.name("accountname"));
		orgTxt.sendKeys(orgName);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		Thread.sleep(2000);

		// navigate to oppertunities page
		driver.findElement(By.linkText("Opportunities")).click();
		driver.findElement(By.xpath("//img[@title='Create Opportunity...']")).click();

		WebElement opNameTxt = driver.findElement(By.xpath("//input[@name='potentialname']"));
		opNameTxt.sendKeys(opName);

		// selecting related_to dropdown
		WebElement relatedDropdown = driver.findElement(By.id("related_to_type"));
		wutil.select("Organizations", relatedDropdown);
		
		

		String parentId = driver.getWindowHandle();
		driver.findElement(By.xpath("//input[@id='related_to_display']/following-sibling::img")).click();

		// switching to child window
		wutil.switchToWindow(driver, "Accounts&action");
		
		driver.findElement(By.id("search_txt")).sendKeys(orgName);
		driver.findElement(By.xpath("//input[@type='button']")).click();

		driver.findElement(By.xpath("//a[text()='" + orgName + "']")).click();

		//switching to parent
		driver.switchTo().window(parentId);

//			WebElement calendar = driver.findElement(By.id("jscal_trigger_closingdate"));
//			calendar.click();
//			Thread.sleep(3000);
//			//select current month and year
//			while(true) {
//				 String currentMonth_Year = driver.findElement(By.xpath("(//div[@class='calendar'])[6]/descendant::td[@class='title']")).getText();
//				 if(currentMonth_Year.equals(expMonth_year)) {
//					 break;
//				 }
//				 driver.findElement(By.xpath("(//div[@class='calendar'])[6]/descendant::td[text()='›']")).click();
//				 
//			}
		String StartDate = jutil.getSystemDateYYYYMMDD();
		String endDate = jutil.getRequiredDateYYYYMMDD(2);
		Date dateobj = new Date();
		

		WebElement endText = driver.findElement(By.xpath("//input[@name='closingdate']"));
		endText.clear();
		endText.sendKeys(endDate);

		WebElement salesTxt = driver.findElement(By.xpath("//select[@name='sales_stage']"));
		wutil.select(salesTxt, "Qualification");
		
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

		// validation of sales_stage
		String actualSales_stage = driver.findElement(By.id("dtlview_Sales Stage")).getText();
		System.out.println(actualSales_stage);

		if (actualSales_stage.equals(sales_Stage)) {
			System.out.println(sales_Stage + " is added successfully");
		} else {
			System.out.println("failed to add salesstage");
		}
		
		//logout
		WebElement logIcon = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
		wutil.moveToElement(driver, logIcon);
		driver.findElement(By.linkText("Sign Out")).click();

	}

}
