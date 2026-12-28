package Resideo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Youtube_Buffer_Time {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.youtube.com");

        // Search for the video
        WebElement searchBox = driver.findElement(By.name("search_query"));
        searchBox.sendKeys("Tom and Jerry");
        searchBox.sendKeys(Keys.ENTER);

        Thread.sleep(3000);

        // Click the first video
        driver.findElement(By.xpath("(//a[@id='video-title'])[1]")).click();

        

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // -------------------------------
        // Measure Initial Buffer Time
        // -------------------------------
        long start = System.currentTimeMillis();
    

        waitForVideoToPlay(driver);

        long end = System.currentTimeMillis();
       

        double initialBuffer = (end - start) / 1000.0;

        System.out.println("Initial Buffer Time : " + initialBuffer + " seconds");

        // Play the video for 1 minute
        Thread.sleep(60000);

      

        // -------------------------------
        // Seek to 10 minutes (600 sec)
        // ---------------------------

            long seekStart = System.currentTimeMillis();
            

            js.executeScript(
                    "document.querySelector('video').currentTime = 600;");

            waitForVideoToPlay(driver);

            long seekEnd = System.currentTimeMillis();
           

            double seekBuffer = (seekEnd - seekStart) / 1000.0;

            System.out.println("Buffer Time after seeking to 10 min : "
                    + seekBuffer + " seconds");

       

        driver.quit();
    }

    public static void waitForVideoToPlay(WebDriver driver) {

        JavascriptExecutor js = (JavascriptExecutor) driver;//typecaste because video properties belong to dom 

        long timeout = System.currentTimeMillis() + 30000;//checks untill 30 sec from now

        while (System.currentTimeMillis() < timeout) {

            Boolean paused = (Boolean) js.executeScript(
                    "return document.querySelector('video').paused;");//true---video loaded but user didnt press play
            //false =---video is playing

            Long readyState = ((Number) js.executeScript(
                    "return document.querySelector('video').readyState;")).longValue();
            //returns int 0 to 4 ---- so 2 loaded with current frame and 4 is complete loaded no buffer so it should be between 2 and 4

            if (!paused && readyState == 4) {
                break;
            }

            
    }
    }
}
