package practice_Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowRoot_automationTest {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		SearchContext host = driver.findElement(By.id("shadow_host")).getShadowRoot();
		host.findElement(By.cssSelector("input[type='text']")).sendKeys("abcd0");
		host.findElement(By.cssSelector("input[type='checkbox']")).click();
		host.findElement(By.cssSelector("input[type='file']")).sendKeys("C:\\Users\\my pc\\Desktop\\countTable.html");
		
	}

}
