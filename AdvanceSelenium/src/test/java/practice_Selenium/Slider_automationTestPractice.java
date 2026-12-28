package practice_Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Slider_automationTestPractice {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement slider1 = driver.findElement(By.xpath("//span[@class='ui-slider-handle ui-corner-all ui-state-default']"));
		WebElement slider2 = driver.findElement(By.xpath("(//span[@class='ui-slider-handle ui-corner-all ui-state-default'])[2]"));
		WebElement slider = driver.findElement(By.id("slider-range"));

		Actions act=new Actions(driver);
		act.clickAndHold(slider1).moveByOffset(15, 0).release().build().perform();
		WebDriverWait ew= new WebDriverWait(driver, Duration.ofSeconds(10));
		ew.until(ExpectedConditions.elementToBeClickable(slider2));
		act.clickAndHold(slider2).moveByOffset(59, 0).release().build().perform();
		  String value = driver.findElement(By.id("amount")).getAttribute("value");
	        System.out.println(value);
	}

}
