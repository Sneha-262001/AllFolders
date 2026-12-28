package practice_Selenium;

import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class ChromeOptns {
	
	@Test
	public void chroemoptnsc() {
		
		//how to handle ssl certified application
		/*ChromeOptions optns= new ChromeOptions();
		optns.addArguments().setAcceptInsecureCerts(true);
		WebDriver driver=new ChromeDriver(optns);
		driver.get("https://expired.badssl.com/");*/
		//we get ssl handshake exception when we use broken links lso
		
		ChromeDriver d=new ChromeDriver();
		Capabilities cap = d.getCapabilities();
		System.out.println(cap.getBrowserVersion());
	}
	
	
}
