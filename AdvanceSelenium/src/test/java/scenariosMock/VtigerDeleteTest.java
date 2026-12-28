package scenariosMock;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VtigerDeleteTest {
	public static void main(String[] args) {
		WebDriver d=new ChromeDriver();
		d.get("http://localhost:8888/index.php?action=index&module=Home");
		d.findElement(By.name("user_name")).sendKeys("admin");
		d.findElement(By.name("user_password")).sendKeys("admin");
		d.findElement(By.id("submitButton")).click();
		d.findElement(By.linkText("Organizations")).click();
		List<WebElement> eles = d.findElements(By.xpath("(//table[@class='lvtBg']/tbody/tr[1]/td//input[@type='checkbox'])[position()>=5 and position()<=15]"));
	for(WebElement ele:eles) {
		ele.click();
	}
	d.findElement(By.xpath("//input[@value='Delete']")).click();
	d.switchTo().alert().accept();
	}
	

}
