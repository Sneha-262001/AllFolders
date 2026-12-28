package scenariosMock;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class Car_Test {
public static void main(String[] args) throws Exception {
	
	ChromeOptions option=new ChromeOptions();
	option.addArguments("--disable-notifications");
	
	WebDriver driver=new ChromeDriver(option);
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	
	driver.get("https://www.cardekho.com/");
	
	Actions action=new Actions(driver);
	
	WebElement newcars = driver.findElement(By.xpath("//span[text()='NEW CARS ']"));
	action.moveToElement(newcars).perform();
	
	Thread.sleep(3000);
	WebElement elecar = driver.findElement(By.xpath("//span[text()='Electric Cars ']"));
	action.moveToElement(elecar).perform();
	
	WebElement allelecar = driver.findElement(By.xpath("//span[text()='All Electric Cars']"));
	action.moveToElement(allelecar).click().perform();
	
	WebElement brand = driver.findElement(By.xpath("//li[@title='Brand']"));
	action.moveToElement(brand).click().perform();
	
	driver.findElement(By.id("bmvBrand")).sendKeys("tata");
	
	WebElement bmw =driver.findElement(By.xpath("//li[text()=' Tata']"));
	
     action.moveToElement(bmw).click().perform();
	Thread.sleep(3000);
	WebElement button=driver.findElement(By.xpath("//li[@class='gsc_col-md-4 gsc_col-sm-4 gsc_col-xs-12']/button[.='Search']"));

	Thread.sleep(3000);
	button.click();

	List<WebElement> caroption = driver.findElements(By.xpath("//div[@class='gsc_col-sm-7 gsc_col-xs-8 gsc_col-md-8 listView holder']/descendant::a[@class='slink  ']"));
	
//	for(WebElement car:caroption) {
//		String carname = car.getText();
//		System.out.println(carname);
//	}
	
	List<WebElement> priceoption = driver.findElements(By.xpath("//div[@class='price']"));
//	for(WebElement price:priceoption) {
//		String pri = price.getText();
//		System.out.println(pri);
//	}
	
	FileInputStream multiCell = new FileInputStream("./src/test/resources/TestData3.xlsx");
	Workbook work = WorkbookFactory.create(multiCell);
	Sheet sheet = work.createSheet("Cartest");
	
	for(int i=0;i<caroption.size();i++) {
		sheet.createRow(i).createCell(0).setCellValue(caroption.get(i).getText());
		sheet.getRow(i).createCell(1).setCellValue(priceoption.get(i).getText());

		FileOutputStream fos=new FileOutputStream("./src/test/resources/TestData3.xlsx");
		work.write(fos);
	}

}
	
}
