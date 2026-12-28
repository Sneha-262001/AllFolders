package practice_Selenium;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import genenricLibraries.ExcelUtils;
import genenricLibraries.FileUtils;
import genenricLibraries.JavaUtils;
import genenricLibraries.WebDriverUtils;

public class CreatePurchaseOrderTest {

	public static void main(String[] args) throws InterruptedException, Exception {

		//launch the browser
		//generate random number
		WebDriver driver=null;

		//create object of generic utils class
		FileUtils flib=new FileUtils();
		ExcelUtils elib=new ExcelUtils();
		JavaUtils jlib=new JavaUtils();

		//read data from property file generic utility
		String BROWSER =flib.readDataFromPropertyFile("browser");
		String URL =flib.readDataFromPropertyFile("url");
		String UN =flib.readDataFromPropertyFile("username");
		String PWD =flib.readDataFromPropertyFile("password");
		
		
		/*	String BROWSER = p.getProperty("browser");
		String URL = p.getProperty("url");
		String UN = p.getProperty("username");
		String PWD = p.getProperty("password");*/

		//launch the browser
		if(BROWSER.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
		}
		else if(BROWSER.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
		}
		else {
			driver=new EdgeDriver();
		}
		
		WebDriverUtils wlib= new WebDriverUtils();
		wlib.maximizeWindow(driver);
		//enter URL
		driver.get(URL);
		wlib.waitForPageToLoad(driver, 10);
		//login to the application
		driver.findElement(By.name("user_name")).sendKeys(UN);
		driver.findElement(By.name("user_password")).sendKeys(PWD);
		driver.findElement(By.id("submitButton")).click();
		String title=driver.getTitle();

		Thread.sleep(2000);
		driver.findElement(By.linkText("Products")).click();
		driver.findElement(By.xpath("//img[@title='Create Product...']")).click();
		String ProductName = elib.readDataFromExcel("ProductName", 0, 1)+jlib.getRandom();
		driver.findElement(By.name("productname")).sendKeys(ProductName);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		Thread.sleep(2000);
		String actual = driver.findElement(By.xpath("//span[@class='lvtHeaderText']")).getText();
		if(actual.contains(ProductName)) {
			System.out.println("Product created successfully");
		}
		else {
			System.out.println("Product creation not successful");
		}
		String Nvendor = elib.readDataFromExcel("vendorname", 1, 1);
		WebElement dpdown = driver.findElement(By.id("qccombo"));
		Select s=new Select(dpdown);
		s.selectByVisibleText(Nvendor);
		wlib.dropdownUsingVisibleText(dpdown, Nvendor);
		Thread.sleep(2000);
		String vendorName = elib.readDataFromExcel("VendorName", 0, 1)+jlib.getRandom();
		driver.findElement(By.name("vendorname")).sendKeys(vendorName);
		driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();
		String actual1 = driver.findElement(By.xpath("//span[@class='lvtHeaderText']")).getText();
		if(actual1.contains(vendorName)) {
			System.out.println("vendorName created successfully");
		}
		else {
			System.out.println("vendorName creation not successful");
		}
		Thread.sleep(2000);
		//creating purchase order details
		driver.findElement(By.linkText("Create Purchase Order")).click();
		Thread.sleep(2000);
		String subject = elib.readDataFromExcel("PurchaseOrder", 0, 1)+jlib.getRandom();
		driver.findElement(By.cssSelector("input[name='subject']")).sendKeys(subject);
		driver.findElement(By.xpath("(//img[@src='themes/softed/images/select.gif'])[1]")).click();
		
		
		//String parent = driver.getWindowHandle();

		/*for (String wh : driver.getWindowHandles()) {
			if (!wh.equals(parent)) {
				driver.switchTo().window(wh);
				break;
			}
		}*/
		Thread.sleep(2000);
		//switching to vendorname window
		wlib.switchToWindow(driver, "Vendors&action");

		Thread.sleep(2000);
		driver.findElement(By.id("search_txt")).sendKeys(vendorName);
		driver.findElement(By.name("search")).click();
		Thread.sleep(1000);
		driver.findElement(By.linkText(vendorName)).click();
		Thread.sleep(2000);
		//switching back to the main window
		wlib.switchToWindow(driver, title);

		Thread.sleep(2000);
		WebElement it = driver.findElement(By.xpath("//b[text()='Item Name']"));
		/*Actions a=new Actions(driver);
		a.moveToElement(it);*/
		wlib.mouseHover(driver, it);
	/*	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='cpy']/following-sibling::b[text()='Copy Shipping address']"))).click();*/
		wlib.waitUntilEleToBeClickable(driver, 10, it);
		
		
		driver.findElement(By.xpath("//b[text()='Copy Billing address']/preceding-sibling::input[@name='cpy']")).click();
		driver.findElement(By.cssSelector("textarea[name='bill_street']")).sendKeys("7th, kr road,Bengaluru-90");
		driver.findElement(By.name("ship_street")).sendKeys("7th, kr road,Bengaluru-90");
		driver.findElement(By.id("searchIcon1")).click();
	/*	Set<String> allwh1 = driver.getWindowHandles();
		for(String wh1:allwh1) {
			driver.switchTo().window(wh1);
			String current1 = driver.getWindowHandle();
			if(!current1.equals(parent)) {
				break;
			}
		}*/Thread.sleep(2000);
		wlib.switchToWindow(driver, "Products&action");
		driver.findElement(By.name("search_text")).sendKeys(ProductName);
		driver.findElement(By.name("search")).click();
		driver.findElement(By.linkText(ProductName)).click();
		wlib.switchToWindow(driver, "PurchaseOrder&action");
		driver.findElement(By.id("qty1")).sendKeys("1");
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		
		
	//	WebElement pOrderNo = driver.findElement(By.xpath("//td[contains(text(),'PO1')]"));
		
		
		//Sign out
		driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']")).click();
		WebElement signout = driver.findElement(By.linkText("Sign Out"));
		wlib.mouseHoverAndClickonEle(driver, signout);
		driver.quit();
	}
	}

