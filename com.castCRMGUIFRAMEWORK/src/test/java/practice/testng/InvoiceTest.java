package practice.testng;

import org.jspecify.annotations.Nullable;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.comcast.crm.baseclassutility.BaseClass;

@Listeners(com.comcast.crm.listenerutility.ListenerImpClass.class)
public class InvoiceTest extends BaseClass{
@Test
	public void createInvoiceTest() {
		System.out.println("executing create invoice test");
		
		String actTitle = driver.getTitle();
		Assert.assertEquals(actTitle, "login");
		System.out.println("step 1");
		System.out.println("step 2");
		System.out.println("step 3");
	}
	@Test
	public void createInvoiceWithContactTest() {
		System.out.println("execute createInvoiceWithContactTest");
		System.out.println("Step 1");
		System.out.println("Step 2");
		System.out.println("Step 3");
	}
}
