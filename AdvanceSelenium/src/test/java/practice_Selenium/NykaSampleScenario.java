package practice_Selenium;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class NykaSampleScenario {

	@Test
	public void nykaa() throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.nykaa.com/");

		Actions a = new Actions(driver);
		a.scrollToElement(driver.findElement(By.xpath("//a[@aria-label='Blockbuster_Bodycare_06032026']"))).perform();
		driver.findElement(By.xpath("//a[@aria-label='Blockbuster_Bodycare_06032026']")).click();

		String pwh = driver.getWindowHandle();
		// Fetch ONLY cards that have a discount span inside — guaranteed!
		List<WebElement> discountedCards = driver.findElements(
				By.xpath("//div[@class='css-1rd7vky'][.//span[@class='css-cjd9an']]"));

		System.out.println(" Products WITH discount: " + discountedCards.size());

		int    maxDiscount = Integer.MIN_VALUE;
		int    minDiscount = Integer.MAX_VALUE;
		String maxName     = "";
		String minName     = "";
		String maxPrice    = "";
		String minPrice    = "";

		// ── No try/catch needed — discount, name, price ALL guaranteed to exist ──
		for (WebElement card : discountedCards) {

			// Discount — 100% exists (XPath filter guarantees it)
			int discountValue = Integer.parseInt(
					card.findElement(By.xpath(".//span[@class='css-cjd9an']")).getText()
					.replaceAll("[^0-9]", ""));

			// Name — exists in every product card
			String name  = card.findElement(By.xpath(".//div[@class='css-xrzmfa']"))
					.getText().trim();

			// Price — exists in every product card
			String price = card.findElement(By.xpath(".//span[@class='css-111z9ua']"))
					.getText().trim();

			// Track highest discount
			if (discountValue > maxDiscount) {
				maxDiscount = discountValue;
				maxName     = name;
				maxPrice    = price;
			}

			// Track lowest discount
			if (discountValue < minDiscount) {
				minDiscount = discountValue;
				minName     = name;
				minPrice    = price;
			}
		}

		// ── Print Results ─────────────────────────────────────────────────────
		System.out.println("===========================================");
		System.out.println("       NYKAA DISCOUNT ANALYSIS            ");
		System.out.println("===========================================");

		System.out.println(" HIGHEST DISCOUNT PRODUCT");
		System.out.println("   Name     : " + maxName);
		System.out.println("   Price    : " + maxPrice);
		System.out.println("   Discount : " + maxDiscount + "% off");

		System.out.println(" LOWEST DISCOUNT PRODUCT");
		System.out.println("   Name     : " + minName);
		System.out.println("   Price    : " + minPrice);
		System.out.println("   Discount : " + minDiscount + "% off");

		driver.findElement(By.xpath("//div[@class='css-1rd7vky']/descendant::div[text()='"+maxName +"']")).click();
		//switch window
		Set<String> allwh = driver.getWindowHandles();
		for(String wh:allwh) {
			if(!wh.equals(pwh)) {
				driver.switchTo().window(wh);
				break;
			}
		}
		Thread.sleep(2000);
		//entering pin code
		driver.findElement(By.name("pin code")).sendKeys("560061");
		Thread.sleep(2000);
		//click on check button
		WebElement checkBtn = driver.findElement(By.xpath("//button[text()='Check']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkBtn);
		Thread.sleep(2000);
		//to checkavailabilitys
		String text="Shipping to:";
		String actText = driver.findElement(By.xpath("//div[contains(text(),'Shipping to:')]")).getText();
		System.out.println(actText);

		if (actText.contains("Shipping to:")) {       
			System.out.println("Available");
		} else {
			System.out.println("Not available");
		}
		Thread.sleep(2000);
		//add to bag
		WebElement addToBagBtn = driver.findElement(By.xpath("//div[@class='css-vp18r8']/button[contains(@class,'css-13zjqg6')]"));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", addToBagBtn);
		//click on bag icon
		Thread.sleep(2000);
		driver.findElement(By.id("header-bag-icon")).click();
		//click oncoupon
		driver.findElement(By.xpath("//div[@class=\"css-p2drj8\"]")).click();
		Thread.sleep(2000);
		//verifyno coupon
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement noCouponMsg = wait.until(
		    ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//p[contains(text(),'You seem to have no coupons')]")));

		// Now safely check
		if (noCouponMsg.isDisplayed()) {
		    System.out.println("Verified: No coupon message displayed correctly");
		} else {
		    System.out.println("Coupon message not visible");
		}
	}
}
