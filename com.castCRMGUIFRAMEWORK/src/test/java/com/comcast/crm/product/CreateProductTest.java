package com.comcast.crm.product;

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

import com.comcast.crm.generic.fileUtility.ExcelUtility;
import com.comcast.crm.generic.fileUtility.FileUtility;
import com.comcast.crm.generic.webdriverUtility.JavaUtility;
import com.comcast.crm.generic.webdriverUtility.WebDriverUtility;

public class CreateProductTest {

	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException {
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
		String pName = eutil.getDataFromExcel("Product", 1, 2) + r;
		System.out.println(pName);
		String vendorName = eutil.getDataFromExcel("Product", 1, 3) + r;
		String unitPrice = eutil.getDataFromExcel("Product", 1, 4);
		System.out.println(unitPrice);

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

		// navigate to product page
		driver.findElement(By.linkText("Products")).click();
		driver.findElement(By.xpath("//img[@title=\"Create Product...\"]")).click();

		WebElement pnameText = driver.findElement(By.xpath("//input[@name='productname']"));
		pnameText.sendKeys(pName);

		String StartDate = jutil.getSystemDateYYYYMMDD();
		System.out.println(StartDate);
		String endDate = jutil.getRequiredDateYYYYMMDD(15);
		System.out.println(endDate);

		driver.findElement(By.id("jscal_field_sales_start_date")).sendKeys(StartDate);
		driver.findElement(By.id("jscal_field_sales_end_date")).sendKeys(endDate);

		WebElement uPriceTxt = driver.findElement(By.id("unit_price"));
		uPriceTxt.clear();
		uPriceTxt.sendKeys(unitPrice);

		WebElement vat = driver.findElement(By.id("tax1_check"));
		vat.click();
		boolean vatcheck = vat.isSelected();
		System.out.println(vatcheck);
		Thread.sleep(2000);

		// vat price
		String vatPrice = driver.findElement(By.id("tax1")).getText();
		System.out.println(vatPrice);

		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

		// validation of prod
		String actPname = driver.findElement(By.id("dtlview_Product Name")).getText();
		if (actPname.equals(pName)) {
			System.out.println(pName + " is added successfully");
		} else {
			System.out.println(" failed to add pname");
		}

		// validation of unit price
		String actUnitPrice = driver.findElement(By.id("mouseArea_Unit Price")).getText();
		System.out.println(actUnitPrice);
		if (actUnitPrice.equals(unitPrice)) {
			System.out.println(unitPrice + " added successfully");
		} else {
			System.out.println("failed to add unitprice");
		}
		String actVatPrice = driver.findElement(By.xpath("//td[contains(text(),'4.500')] ")).getText();
		System.out.println(actVatPrice);
		if (actVatPrice.equals(vatPrice)) {
			System.out.println(vatPrice + " is added successfully");
		} else {
			System.out.println("failed to add vat price");
		}
		
		WebElement logIcon = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
		wutil.moveToElement(driver, logIcon);
		driver.findElement(By.linkText("Sign Out")).click();

	}

}
