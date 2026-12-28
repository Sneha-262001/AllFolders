package practice_Selenium;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

public class ScreenShotFullPage {

	@Test
	public void Screensht() throws IOException {
		FirefoxDriver driver=new FirefoxDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		File src = driver.getFullPageScreenshotAs(OutputType.FILE);
		File dest=new File("./screenshot/fullpagescc.png");
		FileHandler.copy(src,dest);
	}
}