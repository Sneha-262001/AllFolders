package scenariosMock;

import java.time.Duration;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class DemoAppsWatchTest {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoapps.qspiders.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//main[contains(@class,'w-[100%] h-[14.5rem]')]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//section[text()='Browser Windows']")).click();
		Thread.sleep(3000);
		driver.findElement(By.linkText("Multiple Windows")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[text()='Shop Now']")).click();
		Set<String> allwh = driver.getWindowHandles();
		String parent = driver.getWindowHandle();
		String exptitle="https://demoapps.qspiders.com/ui/browser/product/1";
	
		for(String wh:allwh) {
			driver.switchTo().window(wh);
			String acttitle = driver.getCurrentUrl();
			if(acttitle.equalsIgnoreCase(exptitle)) {
				break;
			}
		}
		driver.findElement(By.xpath("//button[text()='Add to Cart']")).click();
		String val = driver.findElement(By.xpath("//article[text()='1']")).getText();
		Assert.assertEquals("1", val);
}
}