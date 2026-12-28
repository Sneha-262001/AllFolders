package serviceContracts;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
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
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import genenricLibraries.BaseClass;
import genenricLibraries.ExcelUtils;
import genenricLibraries.FileUtils;
import genenricLibraries.JavaUtils;
import genenricLibraries.WebDriverUtils;
import objectRepo.HomePage;
import objectRepo.LoginPage;

public class Service_contractTest extends BaseClass{
	
	@Test(groups="regression")
	public  void Service_contractTest() throws Exception {

		String subject = elib.readDataFromExcel("Sheet2", 0, 1)+jlib.getRandom();

		HomePage hp=new HomePage(driver);
		hp.serviceCOntractDpdown("New Service Contract", subject);
		//clicking on the dropdpwn
		/*WebElement dpdown = driver.findElement(By.id("qccombo"));
		Select s=new Select(dpdown);
		//selecting service contract
		s.selectByVisibleText("New Service Contract");
		Thread.sleep(2000);
		driver.findElement(By.id("subject")).sendKeys(subject);
		driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();*/

		//to delete
	/*	driver.findElement(By.cssSelector("input[title='Delete [Alt+D]']")).click();
		Alert a=driver.switchTo().alert();
		System.out.println(a.getText());
		a.accept()*/
		hp.deleteService(driver);


	}

}
