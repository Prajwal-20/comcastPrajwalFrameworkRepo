package practice.testng;

import org.testng.annotations.Test;

public class DependsOn {

	
	@Test 
	public void createContactTest() {
		System.out.println("execute create contact with==>hdfc");
	}
	@Test (dependsOnMethods = "createContactTest")
	public void modifyContact() {
		System.out.println("execute modify contact test==>hdfc==>icici");
	}
	@Test(dependsOnMethods = "modifyContact")
	public void deleteContact() {
		System.out.println("execute delete contact test==>icici");
	}
}
