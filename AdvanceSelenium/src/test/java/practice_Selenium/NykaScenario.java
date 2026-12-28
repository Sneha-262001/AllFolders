package practice_Selenium;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class NykaScenario {
	@Test
	public void nykaa() {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.nykaa.com/");
		Actions a=new Actions(driver);
		a.scrollToElement(driver.findElement(By.xpath("//a[@aria-label='Blockbuster_Bodycare_06032026']"))).perform();
		driver.findElement(By.xpath("//a[@aria-label='Blockbuster_Bodycare_06032026']")).click();
		List<WebElement> discounts = driver.findElements(By.xpath("//span[@class='css-cjd9an']"));
		//	Collections.sort(List<WebElement> discounts);
		List<Integer> discountValues = new ArrayList<>();

		for(WebElement d : discounts)
		{
			String text = d.getText();    
			text = text.replaceAll("[^0-9]", "");  //replace everything which is not a number with space
			int value = Integer.parseInt(text);//convert that string text to int type 
			discountValues.add(value);
		}
		int max = Collections.max(discountValues);
		int min = Collections.min(discountValues);

		System.out.println("Highest Discount: " + max + "%");
		System.out.println("Lowest Discount: " + min + "%");	
		WebElement price = driver.findElement(By.xpath("//span[@class='css-cjd9an']/ancestor::div[@class='css-1rd7vky']/descendant::span[@class='css-111z9ua']"));
		WebElement name = driver.findElement(By.xpath("//span[@class='css-cjd9an']/ancestor::div[@class='css-1rd7vky']/descendant::div[@class='css-xrzmfa']"));
	}
}