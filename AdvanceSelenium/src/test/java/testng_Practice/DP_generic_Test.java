package testng_Practice;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import genenricLibraries.ExcelUtils;

public class DP_generic_Test {
	
	
	@Test(dataProviderClass = StoreDataDataProvider_test.class, dataProvider="excelData")
	public void  getData1(String trainer,String subject) {
		System.out.println(trainer+" "+subject);
	}
	
	@DataProvider
	public Object[][] getData() throws EncryptedDocumentException, IOException {
	
		ExcelUtils elib= new ExcelUtils();
		Object[][] value=elib.excelData("dataprovider");
		return value;
	}
}
