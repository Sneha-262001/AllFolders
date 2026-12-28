package leads;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

import genenricLibraries.BaseClass;
import genenricLibraries.ExcelUtils;
import genenricLibraries.FileUtils;
import genenricLibraries.JavaUtils;
import genenricLibraries.WebDriverUtils;
import objectRepo.HomePage;
import objectRepo.LeadsPage;
import objectRepo.LoginPage;

public class CreateLeadsTest extends BaseClass{
	
	
	@Test(groups="regression")
	public  void CreateLeadsTest() throws Exception {

	
		//login to the application
		/*driver.findElement(By.name("user_name")).sendKeys(UN);
		driver.findElement(By.name("user_password")).sendKeys(PWD);
		driver.findElement(By.id("submitButton")).click();*/
	
		
		String lastname = elib.readDataFromExcel("Contacts", 0, 1)+jlib.getRandom();
		String Org = elib.readDataFromExcel("Organizations", 0, 1)+jlib.getRandom();
		
		HomePage hp=new HomePage(driver);
		hp.getLeadslink().click();
		
		LeadsPage leP=new LeadsPage(driver);
		leP.getCreateLeadBtn().click();
		
		
	//	driver.findElement(By.linkText("Leads")).click();
		//driver.findElement(By.xpath("//img[@title='Create Lead...']")).click();
		
		/*driver.findElement(By.name("lastname")).sendKeys(lastname);
		driver.findElement(By.name("company")).sendKeys(Org);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();*/
		leP.enterTheFields(lastname, Org);
		
		WebElement actual = driver.findElement(By.xpath("//span[@class='dvHeaderText']"));
				String act = actual.getText();
		Assert.assertTrue(act.contains(lastname));
		/*if(actual.contains(lastname)) {
			System.out.println("lead created successfully");
		}
		else {
			System.out.println("lead creation not successful");
		}*/
		//sign out
	/*	driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']")).click();
		WebElement signout = driver.findElement(By.linkText("Sign Out"));
		wlib.mouseHoverAndClickonEle(driver, signout);*/
		

	}

}
