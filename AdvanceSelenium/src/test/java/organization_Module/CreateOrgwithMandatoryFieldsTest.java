package organization_Module;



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
import objectRepo.CreateNewOrganizationPage;
import objectRepo.HomePage;
import objectRepo.LoginPage;
import objectRepo.OrganizationPage;

public class CreateOrgwithMandatoryFieldsTest extends BaseClass {

	@Test(groups="regression")
	public  void CreateOrgwithMandatoryFieldsTest() throws Exception {

		//login to the application
		/*driver.findElement(By.name("user_name")).sendKeys(UN);
		driver.findElement(By.name("user_password")).sendKeys(PWD);
		driver.findElement(By.id("submitButton")).click();*/

		//in home page click on organization link
		HomePage hp=new HomePage(driver);
		//driver.findElement(By.linkText("Organizations")).click();
		hp.getOrganizationslink().click();
		//
		OrganizationPage op=new OrganizationPage(driver);
		op.organization();

		String orgName = elib.readDataFromExcel("Organizations", 0, 1)+jlib.getRandom();
		CreateNewOrganizationPage cp=new CreateNewOrganizationPage(driver);
		cp.createOrganization(orgName);

		Thread.sleep(3000);
		/*driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		//organization name
		driver.findElement(By.xpath("//input[@type='text' and @name='accountname']")).sendKeys(orgName);
		//save button
		driver.findElement(By.xpath("//input[@class='crmbutton small save' and @name='button']")).click();*/

		//validate
		WebElement actual = driver.findElement(By.xpath("//span[@class='dvHeaderText']"));
		Thread.sleep(3000);
		String act = actual.getText();
		Thread.sleep(3000);
		Assert.assertTrue(act.contains(orgName), "Organization not created");
		//validate exp result
		/*if(actual.contains(orgName)) {
			System.out.println("organization created successful");
		}
		else{
			System.out.println("organization is not created");
		}*/
		 Thread.sleep(3000);
	}
}

