package scenariosMock;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Chrome_ShadowRoot {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("chrome://history/");
		
		SearchContext host1 = driver.findElement(By.xpath("//history-app[@id='history-app']")).getShadowRoot();
		
		//SearchContext host2 = host1.findElement(By.cssSelector("history-router[id='router']")).getShadowRoot();
		
		SearchContext host3 = host1.findElement(By.cssSelector("history-toolbar[id='toolbar']")).getShadowRoot();
		SearchContext host4 = host3.findElement(By.cssSelector("cr-toolbar[id='mainToolbar']")).getShadowRoot();
		
		SearchContext host5 = host4.findElement(By.cssSelector("#search")).getShadowRoot();
		host5.findElement(By.cssSelector("#searchInput")).sendKeys("filpkart");
	}

}
