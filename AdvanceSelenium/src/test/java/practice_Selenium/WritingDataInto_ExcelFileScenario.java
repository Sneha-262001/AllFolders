package practice_Selenium;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WritingDataInto_ExcelFileScenario {

	public static void main(String[] args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.name("q")).sendKeys("laptops",Keys.ENTER);
		List<WebElement> ProductName = driver.findElements(By.xpath("//div[@class='RG5Slk']"));
		List<WebElement> Price = driver.findElements(By.xpath("//div[@class='hZ3P6w DeU9vF']"));
		FileInputStream fis = new FileInputStream("./src/test/resources/TestData.xlsx");

		//open the file (workbook is present in the excel)
		Workbook wb=WorkbookFactory.create(fis);
		//create the name of the file
		Sheet sh = wb.getSheet("Sheet4");
		//create row
		Row row = sh.createRow(0);
		//to write the headings
		row.createCell(0).setCellValue("ProductName");
		row.createCell(1).setCellValue("ProductPrice");
		//to write the product name and price
		for(int i=0;i<ProductName.size();i++) {
			if(i<Price.size()) {
				
				String pronmTxt = ProductName.get(i).getText();
				String propriceTxt = Price.get(i).getText();

				row = sh.createRow(i+1);
				row.createCell(0).setCellValue(pronmTxt);
				row.createCell(1).setCellValue(propriceTxt);	
			}		
		}
		FileOutputStream fos=new FileOutputStream("./src/test/resources/TestData.xlsx");
		wb.write(fos);
		wb.close();		
	}
}
