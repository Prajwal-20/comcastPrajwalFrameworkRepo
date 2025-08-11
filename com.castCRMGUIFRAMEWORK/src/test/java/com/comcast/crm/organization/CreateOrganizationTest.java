package com.comcast.crm.organization;

import java.io.IOException;
import java.time.Duration;
import java.util.Random;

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
import com.comcast.crm.objectrepositoryutility.CreateNewOrganizationPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;

import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepositoryutility.OrganizationPage;

public class CreateOrganizationTest {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		FileUtility futil = new FileUtility();
		ExcelUtility eutil = new ExcelUtility();
		JavaUtility jutil = new JavaUtility();
		WebDriverUtility wutil = new WebDriverUtility();

		int r = jutil.getRandomNumber();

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

		String orgName = eutil.getDataFromExcel("Org", 1, 2) + r;
		System.out.println(orgName);

		// url
		driver.get(URL);

		// maximize
		wutil.WindowMax(driver);

		// implicitwait
		wutil.waitForPageToLoad(driver);

		// login using pom
		LoginPage lp = new LoginPage(driver);
		lp.loginToApp(URL,UN, PWD);
//		driver.findElement(By.name("user_name")).sendKeys(UN);
//		driver.findElement(By.name("user_password")).sendKeys(PWD);
//		driver.findElement(By.id("submitButton")).click();

		// navigate to organization from pom
		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();
		
		//New organization page from pom
		OrganizationPage nop = new OrganizationPage(driver);
		nop.getCreateNewOrgBtn().click();
		
	//	driver.findElement(By.linkText("Organizations")).click();
	//	driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		
      //create new Organization page from pom
		CreateNewOrganizationPage cnop = new CreateNewOrganizationPage(driver);
		cnop.createOrg(orgName);
		//WebElement orgTxt = driver.findElement(By.name("accountname"));
		//orgTxt.sendKeys(orgName);
		//driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

		// org nameinfo page validation from pom
		OrganizationInfoPage oip = new OrganizationInfoPage(driver);
		String actOrgName = oip.getHeadermsg().getText();
		System.out.println(actOrgName);
		
		//String actOrgName = driver.findElement(By.id("dtlview_Organization Name")).getText();
		if (actOrgName.contains(orgName)) {
			System.out.println(actOrgName + " is created");
		} else {
			System.out.println("failed");
		}
		
		//go back to organization page
		hp.getOrgLink().click();
		
		//search for organization
		nop.getSearchBtn().sendKeys(orgName);
		wutil.select("Organization Name", nop.getSearchDD());
		nop.getSearchBtn().click();
		
		//delete organization
		
		WebElement logIcon = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
		wutil.moveToElement(driver, logIcon);
		driver.findElement(By.linkText("Sign Out")).click();

	}

}
