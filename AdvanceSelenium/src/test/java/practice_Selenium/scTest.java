package practice_Selenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
public class scTest {
	
	public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.bbc.com/sport/olympics/paris-2024/medals");
        driver.findElement(By.linkText("Medal results")).click();
        driver.findElement(By.id("discipline-selector")).click();
        String name="Wrestling";
        WebElement sport= driver.findElement(By.xpath("//select[@id=\"discipline-selector\"]/option[.='"+name+"']"));
        sport.click();
        List<WebElement> medals;
        try {
            driver.findElement(By.xpath("//div[@class=\"ssrcss-7dafha-DesktopNames e1dg50ic3\"]/div[contains(@class,'SecondaryName')]"));
            medals = driver.findElements(By.xpath("//div[@class=\"ssrcss-7dafha-DesktopNames e1dg50ic3\"]/div[contains(@class,'SecondaryName')]"));
        } catch (Exception e) {
            medals = driver.findElements(By.xpath("//div[@class=\"ssrcss-7dafha-DesktopNames e1dg50ic3\"]/div[contains(@class,'PrimaryName')]"));
        }
        System.out.println("----"+name+"----");
        for (int i = 0; i < 3; i++) {
            if(i==0){	
                System.out.println("Gold Medal: "+medals.get(0).getText());
            } else if (i==1) {
                System.out.println("Silver Medal: "+medals.get(1).getText());
            }
            else {
                System.out.println("Bronze Medal: "+medals.get(2).getText());
            }
        }
    }
}
