package practice_Selenium;


import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class sample_Flip {
	public static void main(String[] args) throws InterruptedException {
		String exp="MILTON Kool Hexone 600 Insulated Water 465 ml PET Bottl...";
		WebDriver d=new ChromeDriver();
		d.get("https://www.flipkart.com");
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		d.findElement(By.name("q")).sendKeys("bottles",Keys.ENTER);
		Actions a=new Actions(d);
		a.scrollToElement(d.findElement(By.xpath("//span[text()='Next']"))).perform();
		int pagecount=d.findElements(By.xpath("//nav[@class='iu0OAI']/a")).size();
		System.out.println(pagecount);
		for(int i=2;i<=pagecount;i++) {
			try {
				Thread.sleep(4000);
				List<WebElement> elements = d.findElements(By.xpath("//a[@class='pIpigb']"));
				//System.out.println(elements);
				for(WebElement ele:elements) {
					String actual = ele.getText();
					Thread.sleep(4000);
					if(actual.equalsIgnoreCase(exp)) {
						String price = d.findElement(By.xpath("//a[contains(text(),'MILTON Kool Hexone 600 ')]/ancestor::div[@class='RGLWAk']/descendant::div[@class='hZ3P6w']")).getText();
				System.out.println(price);
					}
				}
			}
			catch(Exception e) {	
				a.scrollToElement(d.findElement(By.xpath("//span[text()='Next']"))).perform();
				Thread.sleep(2000);
				d.findElement(By.xpath("//a[text()='"+i+"']")).click();
				//d.findElement(By.xpath("//span[text()='"+i+"']")).click();
			}
		}
	}

}
