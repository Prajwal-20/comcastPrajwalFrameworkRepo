package com.comcast.crm.troubletickets;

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
import org.openqa.selenium.support.ui.Select;

import com.comcast.crm.generic.fileUtility.ExcelUtility;
import com.comcast.crm.generic.fileUtility.FileUtility;
import com.comcast.crm.generic.webdriverUtility.JavaUtility;
import com.comcast.crm.generic.webdriverUtility.WebDriverUtility;

public class CreateTroubleTicketsTest {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub

		// creating objects of generic utility class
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

		// read data from excel

		String title = eutil.getDataFromExcel("Ticket", 1, 2) + r;
		System.out.println(title);
		String priority = eutil.getDataFromExcel("Ticket", 1, 3);
		String severity = eutil.getDataFromExcel("Ticket", 1, 4);
		String status = eutil.getDataFromExcel("Ticket", 1, 5);
		String contact = eutil.getDataFromExcel("Ticket", 1, 6);

		// url
		driver.get(URL);
		
		// maximize
		wutil.WindowMax(driver);

		// implicitwait
		wutil.waitForPageToLoad(driver);
		
		//login
		driver.findElement(By.name("user_name")).sendKeys(UN);
		driver.findElement(By.name("user_password")).sendKeys(PWD);
		driver.findElement(By.id("submitButton")).click();

		// navigate to trouble ticket
		driver.findElement(By.linkText("Trouble Tickets")).click();
		driver.findElement(By.xpath("//img[@title='Create Ticket...']")).click();

		WebElement titleTxt = driver.findElement(By.xpath("//textarea[@name='ticket_title']"));
		titleTxt.sendKeys(title);

		WebElement priorityDrop = driver.findElement(By.xpath("//select[@name='ticketpriorities']"));
		wutil.select(priorityDrop, "High");
		
		WebElement severityDrop = driver.findElement(By.xpath("//select[@name='ticketseverities']"));
		wutil.select(severityDrop, "Major");
		

		String parentWindow = driver.getWindowHandle();
		driver.findElement(By.xpath("//input[@id='parentid']/following-sibling::img")).click();
		// switch to child window
		wutil.switchToWindow(driver, "Contacts&action");
		
		driver.findElement(By.id("search_txt")).sendKeys(contact);
		driver.findElement(By.xpath("//input[@type='button']")).click();
		driver.findElement(By.xpath("//a[contains(text(),'" + contact + "')]")).click();

		driver.switchTo().window(parentWindow);

		WebElement statusDrop = driver.findElement(By.xpath("//select[@name='ticketstatus']"));
		wutil.select(statusDrop, "In Progress");
		

		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

		String actpriority = driver.findElement(By.id("mouseArea_Priority")).getText();
		if (actpriority.equals(priority)) {
			System.out.println(priority + " added successfully");
		} else {
			System.out.println("failed to add priority");
		}

		String actSeverity = driver.findElement(By.id("dtlview_Severity")).getText();
		if (actSeverity.equals(severity)) {
			System.out.println(severity + " added successfully");
		} else {
			System.out.println("failed to add severity");
		}

		//logout
		WebElement logIcon = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
		wutil.moveToElement(driver, logIcon);
		driver.findElement(By.linkText("Sign Out")).click();
	}

}
