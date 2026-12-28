package document;

import static org.testng.Assert.fail;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.List;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.Alert;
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
import objectRepo.DocumentPage;
import objectRepo.HomePage;
import objectRepo.LoginPage;

public class EndToEndDocumentTest extends BaseClass {
	
	@Test(retryAnalyzer=genenricLibraries.IReTryAnalyzerImpClass.class,groups="smoke")
	public  void EndToEndDocumentTest() throws Exception {
		

		//login to the application
		/*driver.findElement(By.name("user_name")).sendKeys(UN);
		driver.findElement(By.name("user_password")).sendKeys(PWD);
		driver.findElement(By.id("submitButton")).click();*/
		
		String exptitle=elib.readDataFromExcel("Document", 0, 1)+jlib.getRandom();
		String editTitle = exptitle+jlib.getRandom();

		//clicking on documents
		HomePage hp=new HomePage(driver);
		hp.getDocumentsllink().click();
		//driver.findElement(By.linkText("Documents")).click();
		//clicking on create documents
		DocumentPage dp=new DocumentPage(driver);
		dp.getNewDocumentBtn().click();
		
	//	driver.findElement(By.xpath("//img[@title='Create Document...']")).click();
		//entering the name in the textfield
		
		//driver.findElement(By.cssSelector("input[name='notes_title']")).sendKeys(exptitle);
		//save button
		//driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();
		dp.saveDoc(exptitle);
		
		
		//clicking on edit button
		Thread.sleep(3000);
		//driver.findElement(By.name("Edit")).click();
		dp.getEditBtn().click();
		//entering the new title in the text field
		Thread.sleep(3000);
		/*WebElement newTitle = driver.findElement(By.cssSelector("input[name='notes_title']"));
		newTitle.sendKeys(editTitle);*/
		dp.editDoc(editTitle);
		
		//save button
		Thread.sleep(3000);
	/*	driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();
		driver.findElement(By.name("Delete")).click();
		Alert a=driver.switchTo().alert();
		a.accept();*/
		dp.deleteDoc(driver);
		Assert.fail();
	}
}
