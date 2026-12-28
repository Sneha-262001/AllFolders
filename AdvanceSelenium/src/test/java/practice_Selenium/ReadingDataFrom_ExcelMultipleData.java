package practice_Selenium;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadingDataFrom_ExcelMultipleData {

	public static void main(String[] args) throws Exception {
		FileInputStream fis=new FileInputStream("./src/test/resources/TestData.xlsx");

		Workbook wb=WorkbookFactory.create(fis);

		//fetching the last row number
		Sheet sh=wb.getSheet("Sheet2");
		int lastRow = sh.getLastRowNum();
		int lastCell = sh.getRow(0).getLastCellNum();
		//to get the multiple data 
		for(int i=0;i<=lastRow;i++) {//for reading the rows
			for(int j=0;j<lastCell;j++) {//for reading from the columns
				String value = sh.getRow(i).getCell(j).getStringCellValue();
				System.out.print(value+" ");
			}//if there is an int value in excel sheet then give one single in the beginning and save it
			System.out.println();
		}
	}
}
