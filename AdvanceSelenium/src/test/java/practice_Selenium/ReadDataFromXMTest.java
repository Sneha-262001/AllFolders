package practice_Selenium;

import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public class ReadDataFromXMTest {
	
	@Test
	
	public void readFromXMLFile(XmlTest test) {
		System.out.println(test.getParameter("browser"));
		System.out.println(test.getParameter("url"));
	    System.out.println(test.getParameter("username"));
		System.out.println(test.getParameter("password"));
	}
	
}
