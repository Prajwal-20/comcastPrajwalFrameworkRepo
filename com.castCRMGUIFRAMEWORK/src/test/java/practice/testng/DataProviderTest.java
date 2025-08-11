package practice.testng;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderTest {

	@Test(dataProvider = "getData")
	public void createContactTest(String FN, String Lname, long phno) {
		System.out.println("firstName : "+FN+" lastName : "+Lname+" PhoneNumber : "+phno);
	}
	
	@DataProvider
	public  Object[][] getData() {
		Object[][] objArr= new Object[3][3];
		objArr[0][0]="prajju";
		objArr[0][1]="H N";
		objArr[0][2]= 8892450959l;
		objArr[1][0]="Rahul";
		objArr[1][1]="H N";
		objArr[1][2]=8892450958l;
		objArr[2][0]="Karna";
		objArr[2][1]="H N";
		objArr[2][2]=8892450957l;
		return objArr;
		
	}
	
}
