package practice_Selenium;

import org.testng.annotations.Test;

public class ReadingDataFrom_CommandLine {
	@Test
	public void cmdLine() {
		String BROWSER = System.getProperty("browser");
		String URL = System.getProperty("url");
		String USERNAME = System.getProperty("username");
		String PASSWORD = System.getProperty("browser");
		
		System.out.println(BROWSER);
		System.out.println(URL);
		System.out.println(USERNAME);
		System.out.println(PASSWORD);
	}
}
