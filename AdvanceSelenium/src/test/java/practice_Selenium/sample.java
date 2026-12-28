package practice_Selenium;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class sample {

    public static void main(String[] args) throws Exception {

    	WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://testautomationpractice.blogspot.com/");

        // SLIDER HANDLES
        WebElement leftHandle = driver.findElement(By.xpath("//div[@id='slider-range']/span[1]"));
        WebElement rightHandle = driver.findElement(By.xpath("//div[@id='slider-range']/span[2]"));

        // SLIDER TRACK
        WebElement slider = driver.findElement(By.id("slider-range"));

        int sliderWidth = slider.getSize().width;   // entire width in px
        int min = 0;
        int max = 500;

        // How many pixels is 1 unit?
        double pixelPerUnit = (double) sliderWidth / (max - min);

        // Calculate movement for EXACT 100 and 400
        int leftTarget = (int) Math.round(100 * pixelPerUnit);
        int rightTarget = (int) Math.round((400 - 300) * pixelPerUnit);  
        // because right handle starts at 300

        Actions act = new Actions(driver);

        // Move left handle to 100
        act.clickAndHold(leftHandle)
            .moveByOffset(leftTarget, 0)
            .release()
            .perform();

        // Move right handle to 400 
        act.clickAndHold(rightHandle)
            .moveByOffset(rightTarget, 0)
            .release()
            .perform();

        Thread.sleep(1500);

        String value = driver.findElement(By.id("amount")).getAttribute("value");
        System.out.println("Final Range: " + value);

        Thread.sleep(2000);
        driver.quit();

    }
}
