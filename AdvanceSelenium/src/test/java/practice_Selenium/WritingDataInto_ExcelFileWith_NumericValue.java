package practice_Selenium;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WritingDataInto_ExcelFileWith_NumericValue {

	public static void main(String[] args) throws Exception {
		//identify the path of the excel file
		FileInputStream fis = new FileInputStream("./src/test/resources/TestData.xlsx");
		
		//open the file (workbook is present in the excel)
		Workbook wb=WorkbookFactory.create(fis);
	//	double data1= wb.getSheet("Sheet1").getRow(0).getCell(2).getNumericCellValue();this is the1st method
		Sheet sh = wb.getSheet("Sheet1");
		Cell data1= sh.getRow(0).getCell(2);
		//this is the 2nd method
		DataFormatter format= new DataFormatter();
		String text = format.formatCellValue(data1);
		System.out.println(text);
	}

}
