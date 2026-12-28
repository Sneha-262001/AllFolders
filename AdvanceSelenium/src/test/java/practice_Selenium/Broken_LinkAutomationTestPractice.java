package practice_Selenium;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Broken_LinkAutomationTestPractice {

	public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://testautomationpractice.blogspot.com/");
        List<WebElement> allLinks = driver.findElements(By.tagName("a"));

        System.out.println("Total links: " + allLinks.size());

        for (WebElement link : allLinks) {
            String href = link.getDomAttribute("href");

            try {

                // 2. Convert relative URL → absolute URL
                if (!href.startsWith("http")) {
                    href = "https://testautomationpractice.blogspot.com" + href;
                }

                // 3. Create URL object
                URL url = new URL(href);

                // 4. Open connection
                HttpURLConnection http = (HttpURLConnection) url.openConnection();//open connection return type is url connection
                http.setConnectTimeout(3000);
                http.connect();

                // 5. Check response
                if (http.getResponseCode() >= 400) {
                    System.out.println("BROKEN: " + href + "  -->  " +http.getResponseCode() + " " + http.getResponseMessage());
                }

                http.disconnect();

            } catch (Exception e) {
                System.out.println("FAILED CHECK: " + href + " --> " + e.getMessage());
            }
        }

        driver.quit();
	}
}
