package practice_Selenium;

import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public class PracticeXmlTest {
	@Test
	public void practice(XmlTest t) {
		String Browser = t.getParameter("browser");
		System.out.println(Browser);
		
	}

}
