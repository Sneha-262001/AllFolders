package practice_Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import genenricLibraries.WebDriverUtils;

public class Worldometer_FoodAndAgriSccenarioTest2 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		WebDriverUtils wlib=new WebDriverUtils();
		wlib.maximizeWindow(driver);
		driver.get("https://www.worldometers.info/geography/countries-of-the-world/");
		wlib.waitForPageToLoad(driver, 10);

		//more button
		driver.findElement(By.id("menu-button-5")).click();
		String category = "Food & Agriculture";
		driver.findElement(By.partialLinkText(category)).click();

		//clicking on the country
		String country = "India";
		driver.findElement(By.partialLinkText(country)).click();

		//scroll to the graph
		wlib.scrollToElement(driver, driver.findElement(By.xpath("//*[name()='svg' and @aria-label='Number of Undernourished in India']")));
		//locate points in the graph
		List<WebElement> points = driver.findElements(By.xpath("//*[name()='svg' and @aria-label='Number of Undernourished in India']//*//*[name()='path' and contains(@class,'highcharts-point')]"));

		for (WebElement point : points) {

			// hover on each point
			wlib.mouseHover(driver, point);
			//get tool tip text
			WebElement tooltip = driver.findElement( By.xpath("//*[name()='g' and contains(@class,'highcharts-tooltip')]//*[name()='text']") );

			System.out.println(tooltip.getText());
		}
	}
}

