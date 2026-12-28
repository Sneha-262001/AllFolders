package Resideo;


	import org.openqa.selenium.*;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;

	import java.time.Duration;

	public class YouTubeBufferSimple {

	    static WebDriver driver;
	    static JavascriptExecutor js;

	    // Waits untiw1	wq`l the video is playing and returns the buffering time in seconds
	    static double measureBuffering() throws InterruptedException {
	        long start = System.currentTimeMillis();
	        while (true) {
	            Boolean playing = (Boolean) js.executeScript(
	                    "var v = document.querySelector('video');" +
	                    "return v != null && v.readyState >= 3 && !v.paused && !v.seeking;");
	            if (Boolean.TRUE.equals(playing)) break;
	            Thread.sleep(50);
	        }
	        return (System.currentTimeMillis() - start) / 1000.0;
	    }

	    public static void main(String[] args) throws InterruptedException {
	        driver = new ChromeDriver();
	        js = (JavascriptExecutor) driver;
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	        driver.manage().window().maximize();

	        // 1. Launch YouTube
	        driver.get("https://www.youtube.com");

	        // 2. Search the video
	        WebElement search = wait.until(ExpectedConditions.elementToBeClickable(By.name("search_query")));
	        search.sendKeys("relaxing piano music 1 hour" + Keys.ENTER);

	        // 3. Click the first video and capture the buffering time
	        WebElement video = wait.until(ExpectedConditions.elementToBeClickable(
	                By.cssSelector("ytd-video-renderer a#video-title")));
	        video.click();
	        double startBuffer = measureBuffering();

	        // 4. Play the video for 1 minute
	        Thread.sleep(60000);

	        // 5. Forward the video to 10 minutes and capture the buffering time
	        js.executeScript("document.querySelector('video').currentTime = 600;");
	        double seekBuffer = measureBuffering();

	        // 6. Print the buffering times
	        System.out.println("Initial buffering time : " + startBuffer + " sec");
	        System.out.println("Buffering after 10 min : " + seekBuffer + " sec");

	        driver.quit();
	    }
	}

