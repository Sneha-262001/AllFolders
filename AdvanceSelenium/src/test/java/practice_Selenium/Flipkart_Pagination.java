package practice_Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Flipkart_Pagination {

	public static void main(String[] args) {

		WebDriver driver= new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String name="MILTON Steel Convey 900 Insulated Inner Water 630 ml Plastic Bottle  (Pack of 1, Black)";
		driver.findElement(By.name("q")).sendKeys("bottles",Keys.ENTER);
		while(true) {
			try {

				 WebElement actual = driver.findElement(By.xpath("//a[contains(text(),'MILTON Steel Convey 900')]"));
				 String actname = actual.getText();
				if(name.equalsIgnoreCase(actname)) {
					WebElement price = driver.findElement(By.xpath("//a[contains(text(),'MILTON Steel ')]/ancestor::div[@class='RGLWAk']/descendant::div[@class='hZ3P6w']"));
					String text = price.getText();
					System.out.println("the price of "+name+"is : "+text);
					break;
				}
			}
			catch(Exception e) {
				Actions a=new Actions(driver);
				a.moveToElement(driver.findElement(By.xpath("//div[@class='IApOem']")));
				driver.findElement(By.xpath("//a[.='Next']")).click();
			}
		}
	}
}
