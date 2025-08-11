package practice.testng;

import org.testng.annotations.Test;

import com.comcast.crm.baseclassutility.BaseClass;

public class Kavya extends BaseClass {

	@Test
	public void name() {
		System.out.println("my name is kavya");
	}
	
	@Test
	public void age() {
		System.out.println("40");
	}
	
	
}
