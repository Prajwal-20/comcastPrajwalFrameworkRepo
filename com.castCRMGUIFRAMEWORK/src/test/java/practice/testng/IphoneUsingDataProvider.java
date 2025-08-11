package practice.testng;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.comcast.crm.generic.fileUtility.ExcelUtility;

public class IphoneUsingDataProvider {

	@Test(dataProvider = "getData")
	public void iphoneTest(String brand, String productName) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.amazon.in/");
		
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys(brand,Keys.ENTER);
		WebElement price = driver.findElement(By.xpath("//span[text()='"+productName+"']/ancestor::div[@class='a-section a-spacing-small a-spacing-top-small']/descendant::span[@class='a-price-whole']"));
		
		System.out.println(price.getText());
		driver.quit();
	}
	
	@DataProvider
	public Object[][] getData() throws EncryptedDocumentException, IOException {
		ExcelUtility eutil = new ExcelUtility();
		int rowCount = eutil.getRowCount("Phone");
		Object[][] objArr= new Object[rowCount][2];
		for(int i=0;i<rowCount;i++) {
		objArr[i][0]=eutil.getDataFromExcel("Phone",i+1, 0);
		objArr[i][1]=eutil.getDataFromExcel("Phone", i+1, 1);
		}
		return objArr;
	}
}
