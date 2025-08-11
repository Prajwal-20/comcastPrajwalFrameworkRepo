package practice.testng;

import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public class FetchingFromXml {

	@Test
	public void getData(XmlTest test) {
		System.out.println(test.getParameter("browser"));
		System.out.println(test.getParameter("username"));

	}

}
