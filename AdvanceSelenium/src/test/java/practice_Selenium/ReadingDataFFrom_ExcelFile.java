package practice_Selenium;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadingDataFFrom_ExcelFile {

	public static void main(String[] args) throws Exception {
		
		//identify the path of the excel file
		FileInputStream fis = new FileInputStream("./src/test/resources/TestData.xlsx");
		
		//open the file (workbook is present in the excel)
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");
		Row row = sh.getRow(0);
		Cell cell = row.getCell(0);
		String value = cell.getStringCellValue();
		
		
		String loc = row.getCell(1).getStringCellValue();
		System.out.println(value);
		System.out.println(loc);
		
		//getting data together
		String data= wb.getSheet("Sheet1").getRow(0).getCell(0).getStringCellValue();
		String data1= wb.getSheet("Sheet1").getRow(0).getCell(1).getStringCellValue();
		String data2 = wb.getSheet("Sheet1").getRow(5).getCell(3).getStringCellValue();
		System.out.println(data);
		System.out.println(data1);
		System.out.println(data2);
		wb.close();
	}

}
