package testng_Practice;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;

public class StoreDataDataProvider_test {

	@DataProvider
	public Object[][] storeData() {
		//storing the data
		Object[][] obj=new Object[2][2];
		obj[0][0]="admin";
		obj[0][1]="admin";

		obj[1][0]="admin";
		obj[1][1]="password";

		return obj;
	}

	@DataProvider
	public Object[][] products() {

		Object[][] obj=new Object[2][2];
		obj[0][0]="Laptop";
		obj[0][1]=50000;

		obj[1][0]="Samsung";
		obj[1][1]=30000;

		return obj;
	}
	
	//instead of hard coding the data we store the data in excel
	@DataProvider
	public Object[][] excelData() throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/TestData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("dataprovider");
		int rowCount = sh.getPhysicalNumberOfRows();//instead of taking this the getLastRowNum()+1 
		int cellCount = sh.getRow(0).getLastCellNum();


		Object[][] obj=new Object[rowCount][cellCount];
		for(int i=0;i<rowCount;i++) {
			for(int j=0;j<cellCount;j++) {
				obj[i][j]=sh.getRow(i).getCell(j).getStringCellValue();
			}
		}
		return obj;
	}
}