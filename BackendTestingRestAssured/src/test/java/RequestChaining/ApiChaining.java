package RequestChaining;
/*technique in webservice where we transfer the data from one request to another request is called request chaining
 * RC--used to automate end-end api automation
 * pass data between multiple api
 * 
 * 
 */

import static io.restassured.RestAssured.*;

import java.util.Random;

import org.testng.annotations.Test;

import POJO.CreateEmployeePojo;
import POJO.CreateProjectPojo;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
public class ApiChaining {
@Test
public void deleteProject() {
	Random random=new Random();
	int ranNum = random.nextInt(5000);
	
	CreateProjectPojo pobj=new CreateProjectPojo("Abcfvb"+ranNum,"dfghjk"+ranNum,"Ongoing",0);
	
	Response res = given().contentType("application/json").body(pobj).when().post("http://49.249.29.4:8091/addProject");
res.then().log().all();
String projectID = res.jsonPath().get("projectId");
System.out.println(projectID);



ValidatableResponse res1 = given().delete("http://49.249.29.4:8091/project/"+projectID).then().log().all();
System.out.println(res1.extract().statusCode());
}


@Test
public void addEmployeeToproject() {
	//api1
	Random random=new Random();
	int ranNum = random.nextInt(5000);
	
	CreateProjectPojo pobj=new CreateProjectPojo("Abcfvb"+ranNum,"dfghjk"+ranNum,"Ongoing",0);
	
	Response res = given().contentType("application/json").body(pobj).when().post("http://49.249.29.4:8091/addProject");
res.then().log().all();
String project = res.jsonPath().get("projectName");
System.out.println(project);

//api2---add employee to project
CreateEmployeePojo peobj=new CreateEmployeePojo("QA","12/12/2012","abch123@gmail.com","dfghj"+ranNum,2.5,"9876543210",project,"Role_Employee","fghj"+ranNum);
	
	given().contentType("application/json").body(peobj).when().post("http://49.249.29.4:8091/employees").then()
	.assertThat().statusCode(201)
	.log().all();
	
	
}


@Test
public void getPayrollInformation() {
	//api1----get auth api
	Response res = given().formParam("client_id", "ninza-client").formParam("client_secret","gPQBf1Yxew5OMccMhzos1GefIyiSnXzM")
	.formParam("grant_type","client_credentials")
	
	.when().post("http://49.249.29.4:8180/auth/realms/ninza/protocol/openid-connect/token");
	res.then().log().all();
	String token = res.jsonPath().get("access_token");
	
	
	
	given().auth().oauth2(token).
	get("http://49.249.29.4:8091/admin/payrolls").then().log().all();
	
}


}
