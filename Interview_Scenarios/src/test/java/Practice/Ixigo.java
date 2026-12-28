package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ixigo {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.ixigo.com/");
	WebElement field = driver.findElement(By.xpath("//p[@data-testid='originId']"));
	Thread.sleep(2000);
	field.click();
//	field.clear();
	driver.findElement(By.xpath("//input[contains(@class,'outline-none w-full bg-transparent placeholder:text-disabled pt-3 focus:caret-selection text-primary placeholder:opacity-0 focus:placeholder:opacity-100 font-medium text-lg !pt-5')]")).sendKeys("Noida");
	
		Thread.sleep(5000);
}
}
