package practice.testng;

import org.testng.annotations.Test;

public class DataProviderTaskTest {

	@Test(dataProviderClass = practice.testng.EmpDataTest.class,dataProvider = "getData")
	public void empDetails(String name,String loc,String phno) {
		
		System.out.println("name: "+name+" location: "+loc+" mobileno: "+phno);
	}
	
	
	
	
	
}
