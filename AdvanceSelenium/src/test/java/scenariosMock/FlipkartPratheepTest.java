package scenariosMock;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FlipkartPratheepTest {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Actions a=new Actions(driver);
		WebElement elect = driver.findElement(By.xpath("//span[text()='Electronics']"));
		a.moveToElement(elect).perform();
		Thread.sleep(2000);
		WebElement lapAcc = driver.findElement(By.linkText("Laptop Accessories"));
		a.moveToElement(lapAcc).perform();
		Thread.sleep(2000);
		WebElement mouse = driver.findElement(By.linkText("Mouse"));
		a.moveToElement(mouse).click().perform();
		Thread.sleep(2000);
		List<WebElement> PnRaPr = driver.findElements(By.xpath("(//div[@class=\"nZIRY7\"])[3]/descendant::a[@class=\"pIpigb\"][2]|(//div[@class=\"nZIRY7\"])[3]/descendant::div[@class=\"MKiFS6\"][2]|(//div[@class=\"nZIRY7\"])[3]/descendant::div[@class=\"hZ3P6w\"][2]"));
		for(WebElement ele:PnRaPr) {
			String txt = ele.getText();
			System.out.println(txt);
		}
	}
}
