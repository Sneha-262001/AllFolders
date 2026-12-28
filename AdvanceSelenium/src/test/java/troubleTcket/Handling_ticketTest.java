package troubleTcket;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import genenricLibraries.BaseClass;
import genenricLibraries.ExcelUtils;
import genenricLibraries.FileUtils;
import genenricLibraries.JavaUtils;
import genenricLibraries.WebDriverUtils;
import objectRepo.HomePage;
import objectRepo.LoginPage;
import objectRepo.TroubleTicketPage;

public class Handling_ticketTest extends BaseClass{

	@Test(groups="smoke")
	public  void Handling_ticketTest() throws Exception {

		//driver.findElement(By.name("user_name")).sendKeys(UN);
		//driver.findElement(By.name("user_password")).sendKeys(PWD);
		//driver.findElement(By.id("submitButton")).click();

		//click on  trouble tickets
		HomePage hp=new HomePage(driver);
		hp.getTroubleTicketBtn().click();
		//driver.findElement(By.linkText("Trouble Tickets")).click();
		//create a ticket link
		TroubleTicketPage tp=new TroubleTicketPage(driver);
		tp.getCreateTicketBtn().click();
		//driver.findElement(By.xpath("//img[@title='Create Ticket...']")).click();
		//to enter text to title text field
		String title = elib.readDataFromExcel("TroubleTickets", 0, 1)+jlib.getRandom();
		 tp.ticketCreation(title);
		
		//priority dropdown
		WebElement pdropdown = driver.findElement(By.name("ticketpriorities"));
		String priority = elib.readDataFromExcel("TroubleTickets", 1, 1);
		wlib.dropdownUsingContainsVisibleText(pdropdown, priority);
		
		//Severity dropdown
		WebElement sdropdown = driver.findElement(By.name("ticketseverities"));
		String severity = elib.readDataFromExcel("TroubleTickets", 2, 1);
		wlib.dropdownUsingContainsVisibleText(sdropdown, severity);
		
		//to click on save button
		tp.getSaveBtn().click();
		
		//validate
		 WebElement actual = driver.findElement(By.xpath("//span[@class='dvHeaderText']"));
		 String act = actual.getText();
		 Assert.assertTrue(act.contains(title));
	/*	if(actual.contains(title)) {
			System.out.println("ticket created successfully");
		}
		else {
			System.out.println("ticket creation not successful");
		}*/

		//export trouble ticket
		//driver.findElement(By.xpath("//img[@title='Export Trouble Tickets']")).click();
		tp.getTroubleTicketBtn().click();

		//click on export trouble ticket button
		//driver.findElement(By.name("Export")).click();
		tp.getExportBtn().click();
		Thread.sleep(2000);

	}

}
