package DDT;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class AddMultipleProjects {
@Test(dataProvider = "getData")
public void addProjects(String projectName,String status) {
	
//	String projectName="GoogleCompany";
//	String status="Created";
	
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
public Object[][] getData() {
	Object[][] obj=new Object[3][2];
	obj[0][0]="GoogleAirtle";
	obj[0][1]="Created";
	
	obj[1][0]="Airtel";
	obj[1][1]="OnGoing";
	
	obj[2][0]="Google";
	obj[2][1]="Completed";
	
	return obj;
	
	
	
	
}




}
