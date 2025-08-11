package practice.testng;

import org.testng.annotations.Test;

public class priorityContactTest {
@Test (priority = -1)
	public void createContactTest() {
		System.out.println("execute create contact with==>hdfc");
	}
	@Test (priority = 0)
	public void modifyContact() {
		System.out.println("execute modify contact test==>hdfc==>icici");
	}
	@Test(priority = 1)
	public void deleteContact() {
		System.out.println("execute delete contact test==>icici");
	}
}
