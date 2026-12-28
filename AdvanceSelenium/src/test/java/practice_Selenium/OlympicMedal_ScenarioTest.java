package practice_Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import genenricLibraries.WebDriverUtils;

public class OlympicMedal_ScenarioTest {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver =new ChromeDriver();
		WebDriverUtils wlib=new WebDriverUtils();
		wlib.maximizeWindow(driver);
		wlib.waitForPageToLoad(driver, 20);
		driver.get("https://www.bbc.com/sport/olympics/paris-2024/medals");

		WebElement medalResult = driver.findElement(By.xpath("//span[text()='Medal results']"));
		medalResult.click();

		String sport = "Badminton";
		//dropdown
		WebElement sportDpdown = driver.findElement(By.id("discipline-selector"));
		wlib.dropdownUsingVisibleText(sportDpdown, sport);

		String categorytype = "Men's Singles";
		//2nd dpdown
		WebElement category = driver.findElement(By.id("event-selector"));
		wlib.dropdownUsingVisibleText(category, categorytype);

		Thread.sleep(2000);
		//print the names
		List<WebElement> country;

		try {
			driver.findElement(By.xpath("driver.findElement(By.xpath(\"//div[@class=\\\"ssrcss-7dafha-DesktopNames e1dg50ic3\\\"]/div[contains(@class,'SecondaryName')]\"));"));
			country=driver.findElements(By.xpath("//img[contains(@class,'MedalIcon')]/ancestor::tr/descendant::div[contains(@class,'DesktopNames')]/div[contains(@class,'SecondaryName')]"));
		}
		catch(Exception e) {
			country = driver.findElements(By.xpath("//img[contains(@class,'MedalIcon')]/ancestor::tr/descendant::div[contains(@class,'DesktopNames')]/div[contains(@class,'SecondaryName')]"));	
		}

		for(int i=0;i<country.size();i++) {
			String text=country.get(i).getText();
			System.out.println(text);
		}
	}
}
