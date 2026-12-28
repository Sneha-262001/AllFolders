package TaxEdit;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.List;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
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
import objectRepo.SettingsPage;
import objectRepo.TaxCalculationsPage;

public class EditTaxFromSettingsTest extends BaseClass{
	
	@Test(groups="regression")
	public void EditTaxFromSettingsTest() throws Exception {
		

		//click on settings button
		/*WebElement settings = driver.findElement(By.xpath("//img[@src='themes/softed/images/mainSettings.PNG']"));
		Actions a=new Actions(driver);
		a.moveToElement(settings).click().perform();
		a.moveToElement(driver.findElement(By.linkText("CRM Settings"))).click().perform();*/
		HomePage hp=new HomePage(driver);
		hp.clickOnSettings(driver);
		
		
		Thread.sleep(2000);
		//click on tax calculations button
		SettingsPage s=new SettingsPage(driver);
		s.getTaxCalculationsBtn().click();
	//	driver.findElement(By.partialLinkText("Tax Calculations")).click();
		//click on add tax btn
		TaxCalculationsPage tp=new TaxCalculationsPage(driver);
		tp.getAddTaxBtn().click();
	//	driver.findElement(By.xpath("//td[@id='td_add_tax']/input[@title='Add Tax']")).click();
		String name=elib.readDataFromExcel("Tax", 0, 1)+jlib.getRandom();
		//taxname field
		/*WebElement tName = driver.findElement(By.id("addTaxLabel"));
		tName.clear();
		tName.sendKeys(name);

		//taxvalue field
		WebElement tValue = driver.findElement(By.id("addTaxValue"));
		tValue.clear();
		tValue.sendKeys("10");
		//save
		driver.findElement(By.name("Save")).click();
		Thread.sleep(2000);*/
		tp.addTax(name);
		//to disable checkbox
		// re-locate the table cells AFTER saving (fresh DOM)
		List<WebElement> taxNames = driver.findElements(
				By.xpath("//table[@id='add_tax']/descendant::td[@class='cellLabel small']"));

		for (int i = 0; i < taxNames.size(); i++) {

			// re-fetch the element each time to avoid stale reference
			WebElement ele = driver.findElements(
					By.xpath("//table[@id='add_tax']/descendant::td[@class='cellLabel small']")).get(i);

			String textele = ele.getText();

			if (textele.equals(name)) {
				driver.findElement(By.xpath("//td[contains(text(),'" + name+ "')]/following-sibling::td//img[contains(@src,'enabled.gif')]")).click();
				break;
			}
		}
		String title = "Tax Calculations";
		 WebElement atitle = driver.findElement(By.xpath("//a[contains(text(),'Tax Calculations')]"));
		 String act = atitle.getText();
		Assert.assertTrue(act.contains(title));
		/*if(atitle.equals(title)) {
			System.out.println("Tax Calculations page found");
		}
		else {
			System.out.println("Tax Calculations page not found");
		}*/


	}

}
