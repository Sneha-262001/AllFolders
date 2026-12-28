package products;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chromium.ChromiumOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import genenricLibraries.BaseClass;
import genenricLibraries.ExcelUtils;
import genenricLibraries.FileUtils;
import genenricLibraries.JavaUtils;
import genenricLibraries.WebDriverUtils;
import objectRepo.HomePage;
import objectRepo.ProductPage;

public class CreateProductTest extends BaseClass {
	
	@Test(groups="smoke")
	public  void CreateProductTest() throws Exception {
		
		String Productname = elib.readDataFromExcel("ProductName", 0, 1)+jlib.getRandom();
		HomePage hp= new HomePage(driver);
		hp.getProductslink().click();
		//driver.findElement(By.linkText("Products")).click();
		ProductPage p=new ProductPage(driver);
		p.getCreateProductBtn().click();
		//driver.findElement(By.xpath("//img[@title='Create Product...']")).click();
		p.createProduct(Productname);
		
		/*driver.findElement(By.name("productname")).sendKeys(Productname);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();*/
		Thread.sleep(2000);
	    WebElement actual = driver.findElement(By.xpath("//span[@class='lvtHeaderText']"));
		String act = actual.getText();
		/*if(actual.contains(Productname)) {
			System.out.println("Product created successfully");
		}
		else {
			System.out.println("Product creation not successful");
		}*/


	}

}
