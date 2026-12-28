package practice_Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import genenricLibraries.WebDriverUtils;

public class BigBasket_ScenarioTest {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.bigbasket.com/");
		WebDriverUtils wlib=new WebDriverUtils();
		wlib.maximizeWindow(driver);
		wlib.waitForPageToLoad(driver, 10);
		driver.findElement(By.xpath("//div[@class='relative h-full']/button[@aria-controls='headlessui-menu-items-:Rimkj6:']")).click();
		

			List<WebElement> mainEle = driver.findElements(By.xpath("//ul[@role='none']/descendant::a[@role='none']"));

			for (int i=0; i<mainEle.size(); i++) {
				mainEle = driver.findElements(By.xpath("//ul[@role='none']/descendant::a[@role='none']")); 
				WebElement ele = mainEle.get(i);
				wlib.mouseHover(driver, ele);
				Thread.sleep(500);
				System.out.println(ele.getText());

				//hover to the middle element
				List<WebElement> middleEle = driver.findElements(By.xpath("(//ul[@role='none'])[2]/li/a"));
				for(int j=0;j<middleEle.size();j++) {
					middleEle = driver.findElements(By.xpath("(//ul[@role='none'])[2]/li/a"));
					WebElement ele1 = middleEle.get(j);
					wlib.mouseHover(driver, ele1);
					Thread.sleep(500);
					System.out.println(ele1.getText());

					List<WebElement> innerEle = driver.findElements(By.xpath("(//ul[@role='none'])[3]/li/a"));
					for(int k=0;k<innerEle.size();k++) {
						innerEle = driver.findElements(By.xpath("(//ul[@role='none'])[3]/li/a"));
						WebElement ele2 = innerEle.get(k);
						wlib.mouseHover(driver, ele2);
						Thread.sleep(500);
						System.out.println(ele2.getText());
					}
					Thread.sleep(3000);
					System.out.println();
				}
			}
		}
	}








