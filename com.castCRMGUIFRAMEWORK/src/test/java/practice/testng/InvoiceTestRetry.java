package practice.testng;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.comcast.crm.baseclassutility.BaseClass;


public class InvoiceTestRetry {
	@Test(retryAnalyzer = com.comcast.crm.listenerutility.RetryAnalyzerImpClass.class)
	public void activateSimTest() {
		System.out.println("executing activateSimTest");
		
		
		Assert.assertEquals("", "login");
		System.out.println("step 1");
		System.out.println("step 2");
		System.out.println("step 3");
}
}