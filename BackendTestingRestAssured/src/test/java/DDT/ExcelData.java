package DDT;

import static io.restassured.RestAssured.given;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Utility.ExcelUtility;

public class ExcelData {
@Test(dataProvider = "getData")
public void readDataFromExcel(String projectName,String status) {
String body="	\r\n"
			
			+ "{\r\n"
			+ "  \"createdBy\": \"Deepak\",\r\n"
			+ "  \"projectName\": \""+projectName+"\",\r\n"
			+ "  \"status\": \""+status+"\",\r\n"
			+ "  \"teamSize\": 0\r\n"
			+ "}";
	
	given().contentType("application/json").body(body).post("http://49.249.29.4:8091/addProject").then().assertThat().statusCode(201).log().all();
	
}


@DataProvider
public Object[][] getData() throws Exception {
	ExcelUtility eu=new ExcelUtility();
	int count = eu.getRowCount("Sheet1");
	Object[][] obj=new Object[count][2];
	for(int i=0;i<count;i++) {
		obj[i][0]=eu.readDataFromExcel("Sheet1", i+1, 0);
		obj[i][1]=eu.readDataFromExcel("Sheet1", i+1, 1);
		
	}
	return obj;
	
	
	
}
}
