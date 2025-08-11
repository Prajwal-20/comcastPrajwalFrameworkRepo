package practice.testng;

import org.testng.annotations.Test;

import com.comcast.crm.baseclassutility.BaseClass;

public class Sadique extends BaseClass{

	@Test
	public void name() {
		System.out.println("my name is Sadique");
	}
	
	@Test
	public void age() {
		System.out.println("my age is 29");
	}
}
