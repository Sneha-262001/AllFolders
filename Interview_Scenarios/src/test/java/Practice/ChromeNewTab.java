package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ChromeNewTab {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.get("chrome://newtab/");
	WebElement ntpApp = driver.findElement(By.tagName("ntp-app"));
	SearchContext shadowRoot = ntpApp.getShadowRoot();
	WebElement element = shadowRoot.findElement(By.id("searchboxContainer"));
	System.out.println(element.isDisplayed());
	
	Actions a = new Actions(driver);

	
	a.sendKeys(Keys.TAB).perform();
	Thread.sleep(1000);

	a.sendKeys(Keys.TAB).perform();
	Thread.sleep(1000);

	a.sendKeys(Keys.TAB).perform();
	Thread.sleep(1000);

	a.sendKeys(Keys.TAB).perform();
	Thread.sleep(1000);

	
	a.sendKeys(Keys.TAB).perform();
	Thread.sleep(1000);
	
	a.sendKeys(Keys.TAB).perform();
	Thread.sleep(1000);

	
	a.sendKeys(Keys.ENTER).perform();
}
}
