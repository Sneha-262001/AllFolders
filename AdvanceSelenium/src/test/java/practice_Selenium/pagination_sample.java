package practice_Selenium;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class pagination_sample {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        String productName = "VR Headset";
        boolean found = false;

        List<WebElement> pages = driver.findElements(By.xpath("//ul[@id='pagination']/li"));
        int pageCount = pages.size();

        for (int i = 1; i <= pageCount; i++) {

            driver.findElement(By.xpath("//ul[@id='pagination']/li[" + i + "]/a")).click();
            Thread.sleep(1000);

            List<WebElement> rows = driver.findElements(By.xpath("//table[@id='productTable']/tbody/tr"));

            for (WebElement row : rows) {

                String name = row.findElement(By.xpath("td[2]")).getText();

                if (name.equalsIgnoreCase(productName)) {

                    row.findElement(By.xpath("td[4]/input")).click();
                    System.out.println("Found on page " + i);
                    found = true;
                    break;
                }
            }

            if (found)
                break;
        }

        if (!found)
            System.out.println("Not Found");

        driver.quit();
    }
}
