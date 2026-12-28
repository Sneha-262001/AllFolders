package practice_Selenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipkart_Pagination1 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.flipkart.com/");

        String productName = "MILTON Steel Convey 900";

        driver.findElement(By.name("q")).sendKeys("bottles", Keys.ENTER);

        boolean productFound = false;

        while (true) {

            List<WebElement> products = driver.findElements(By.xpath("//a[contains(text(),'MILTON Steel Convey 900')]"));

            if (products.size() > 0) {
                WebElement product = products.get(0);
                String txt = product.getText();
                WebElement price = product.findElement(By.xpath("./ancestor::div[@class='RGLWAk']//div[contains(text(),'₹')]"));
                System.out.println("Price of"+ txt+" is : " + price.getText());

                productFound = true;
                break;
            }

            // Click Next if exists
            List<WebElement> nextBtn = driver.findElements(By.xpath("//a[.='Next']"));

            if (nextBtn.size() > 0) {
                nextBtn.get(0).click();
            } else {
                System.out.println("Product not found in pagination");
                break;
            }
        }
        driver.quit();
    }
}
