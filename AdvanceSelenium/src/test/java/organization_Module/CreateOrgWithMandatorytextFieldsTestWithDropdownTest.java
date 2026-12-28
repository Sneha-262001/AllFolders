package organization_Module;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;
//done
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
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import genenricLibraries.BaseClass;
import genenricLibraries.ExcelUtils;
import genenricLibraries.FileUtils;
import genenricLibraries.JavaUtils;
import genenricLibraries.WebDriverUtils;
import objectRepo.ContactsPage;
import objectRepo.CreateNewOrganizationPage;
import objectRepo.HomePage;
import objectRepo.LoginPage;
import objectRepo.OrganizationPage;

public class CreateOrgWithMandatorytextFieldsTestWithDropdownTest extends BaseClass{
	
	@Test
	public  void CreateOrgWithMandatorytextFieldsTestWithDropdownTest() throws Exception {



		String OrgName = elib.readDataFromExcel("Organizations", 0, 1)+jlib.getRandom();
		String industry1 = elib.readDataFromExcel("Organizations", 1, 1);
		String type = elib.readDataFromExcel("Organizations", 2, 1);
		//=elib.readMultipleDataFromExcel("Organizations");


		
		HomePage hp=new HomePage(driver);
		hp.getOrganizationslink().click();
	/*	driver.findElement(By.name("user_name")).sendKeys(UN);
		driver.findElement(By.name("user_password")).sendKeys(PWD);
		driver.findElement(By.id("submitButton")).click();*/

	//	driver.findElement(By.linkText("Organizations")).click();
		OrganizationPage op=new OrganizationPage(driver);
		op.organization();
		//driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		
		
		CreateNewOrganizationPage cnp=new CreateNewOrganizationPage(driver);
		cnp.createOrganizationwithTxtField(OrgName,industry1, type);
		//organization name
		/*driver.findElement(By.xpath("//input[@type='text' and @name='accountname']")).sendKeys(OrgName);

		WebElement dpdown = driver.findElement(By.name("industry"));
		/*Select s=new Select(dpdown);
		s.selectByContainsVisibleText(industry);
		wlib.dropdownUsingContainsVisibleText(dpdown, industry1);

		Thread.sleep(2000);
		WebElement dpdown1 = driver.findElement(By.cssSelector("select[name='accounttype']"));
		/*Select s1=new Select(dpdown1);
		s1.selectByContainsVisibleText(type);
		wlib.dropdownUsingVisibleText(dpdown1, type);
		//click on save button
		driver.findElement(By.xpath("//input[@class='crmbutton small save' and @name='button']")).click();*/
		
		Thread.sleep(2000);
		WebElement actual = driver.findElement(By.xpath("//span[@class='dvHeaderText']"));
		Thread.sleep(2000);
		String act = actual.getText();
		System.out.println(act);
		Assert.assertTrue(act.contains(OrgName),"not successful");
		Thread.sleep(2000);
		//validate exp result
	/*	if(actual.contains(OrgName)) {
			System.out.println("organization created successful");
		}
		else{
			System.out.println("organization is not created");
		}*/

		//Sign out
		/*	Actions a1=new Actions(driver);
		a1.moveToElement(adm).click().perform();
		a1.moveToElement(driver.findElement(By.linkText("Sign Out"))).click().perform();*/
		/*driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']")).click();
		WebElement signout = driver.findElement(By.linkText("Sign Out"));
		wlib.mouseHoverAndClickonEle(driver, signout);*/
	
	}
}
