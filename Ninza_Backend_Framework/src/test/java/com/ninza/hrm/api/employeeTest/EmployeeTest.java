package com.ninza.hrm.api.employeeTest;

import static io.restassured.RestAssured.given;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Random;

import org.hamcrest.Matcher;
import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pojo.CreateEmployeePojo;
import Pojo.CreateProjectPojo;
import io.restassured.http.ContentType;
import io.restassured.response.Response;


public class EmployeeTest {
@Test
public void addEmployee() throws SQLException {
	Random random=new Random();
	int ranNum = random.nextInt(5000);
	String projectName="Abcfvb"+ranNum;
	String empName="dfghj"+ranNum;
	String userName="fghj"+ranNum;
	
	
	CreateProjectPojo pobj=new CreateProjectPojo(projectName,"dfghjk"+ranNum,"Ongoing",0);
	
	Response res = given().contentType("application/json").body(pobj).when().post("http://49.249.29.4:8091/addProject");
res.then().log().all();
//String project = res.jsonPath().get("projectName");
//System.out.println(project);

//api2---add employee to project
CreateEmployeePojo peobj=new CreateEmployeePojo("QA","12/12/2012","abch123@gmail.com",empName,2.5,"9876543210",projectName,"Role_Employee",userName);
	
	given().contentType("application/json").body(peobj).when().post("http://49.249.29.4:8091/employees").then()
	.assertThat().statusCode(201)
	.contentType(ContentType.JSON)
	.and().time(Matchers.lessThan(3000l))
	.log().all();
	//verify employee name in database
	
	boolean flag=false;
	Connection con = DriverManager.getConnection("jdbc:mysql://49.249.29.4:3307/Ninza_Hrm", "root@%", "root");

	ResultSet result = con.createStatement().executeQuery("Select * from employee");
	while(result.next()) {
		if(result.getString(5).equals(empName)) {
			flag=true;
			break;
		}
		
//		    System.out.println("Column 1: " + result.getString(1));
//		    System.out.println("Column 2: " + result.getString(2));
//		    System.out.println("Column 3: " + result.getString(3));
//		    System.out.println("Column 4: " + result.getString(4));
//		    System.out.println("Column 5: " + result.getString(5));
	}
	
	con.close();
//	Assert.assertTrue(flag,"not verified");
}
}
