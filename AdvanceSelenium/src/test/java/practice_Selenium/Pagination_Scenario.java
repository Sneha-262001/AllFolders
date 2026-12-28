package practice_Selenium;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Pagination_Scenario {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Product to search
		String pChargerName = "VR Headset";
		boolean found = false;

		// Count total pages
		List<WebElement> pages = driver.findElements(By.xpath("//ul[@id='pagination']/li"));
		int pageCount = pages.size();

		// Loop through all pages
		for (int i = 1; i <= pageCount; i++) {

			// Click page number
			driver.findElement(By.xpath("//ul[@id='pagination']/li[" + i + "]/a")).click();
			Thread.sleep(1200); // wait for table to refresh

			// Get all rows of the table
			List<WebElement> rows = driver.findElements(By.xpath("//table[@id='productTable']/tbody/tr"));

			for (WebElement row : rows) {

				// Get product name column (2nd column)
				String name = row.findElement(By.xpath("td[2]")).getText();

				if (name.equals(pChargerName)) {

					WebElement checkbox = row.findElement(By.xpath("td[4]/input[@type='checkbox']"));
					checkbox.click();

					System.out.println("Found");
					found = true;
					break;
				}
			}

			if (found) break;
		}

		if (!found) 
			System.out.println("not found");
	}
}
