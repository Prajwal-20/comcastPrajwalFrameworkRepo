package practice.testng;

import java.time.Duration;
import java.util.concurrent.ConcurrentHashMap.KeySetView;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class PhoneTest {
	@Test(dataProvider = "getData")
	public void phoneInfoTest(String brand, String productName) {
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
	public Object[][] getData() {
		Object[][] objArr=new Object[3][2];
		objArr[0][0]="iphone";
		objArr[0][1]="Apple iPhone 15 (128 GB) - Blue";
		objArr[1][0]="iphone";
		objArr[1][1]="Apple iPhone 15 (256 GB) - Black";
		objArr[2][0]="iphone";
		objArr[2][1]="Apple iPhone 13 (128GB) - Green";
		return objArr;
	}

}
