package practice.testng;


import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class ConFiguration {
	
	@BeforeSuite
	public void configBS() {
		System.out.println("executing before suit");
	}
	@BeforeClass
	public void configBC() {
		System.out.println("executing before class");
	}
	
	@BeforeMethod
	public void configBM() {
		System.out.println("executing before method");
	}
	
	@Test
	public void createcontactTest() {
		System.out.println("executing create contact test");
	}
	@Test
	public void createcontactDateTest() {
		System.out.println("executing create contact Date test");
	}
	
	@AfterMethod
	public void configAM() {
		System.out.println("executing after method");
	}
	@AfterClass
	public void configAC() {
		System.out.println("executing after class");
	}
	@AfterSuite
	public void configAs() {
		System.out.println("executing after suit");
	}
	

}
