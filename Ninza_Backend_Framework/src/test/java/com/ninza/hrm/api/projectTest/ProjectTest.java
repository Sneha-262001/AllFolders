package com.ninza.hrm.api.projectTest;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.ninza.hrm.api.generic.BaseApiClass;
import com.ninza.hrm.api.generic.FileUtils;

import Pojo.ProjectPojo;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.Random;

public class ProjectTest extends BaseApiClass {
	FileUtils flib=new FileUtils();
	ProjectPojo poj;
@Test
public void createProjectTest() throws Exception {
	String act_msg="Successfully Added";
	String projectName;
	
	Random random=new Random();
	int ranNum = random.nextInt(5000);
 projectName="Abgch"+ranNum;
	
	poj=new ProjectPojo(projectName,"created","fghnj",0);
	Response res = given().
//			contentType(ContentType.JSON)
			spec(specObj)//next to given 
			.body(poj).when().post("http://49.249.29.4:8091/addProject");
	res.then(). assertThat().statusCode(201).
	assertThat().time(Matchers.lessThan(3000L)).
//	assertThat().contentType(ContentType.JSON).
	spec(resobj).//it has to be at end
	
	
	log().all();
String ActMsg=res.jsonPath().get("msg");
Assert.assertEquals(ActMsg, act_msg);

//verify same project in database
boolean flag=false;
Connection con = DriverManager.getConnection(flib.readDataFromPropertyFile("DbUrl"),flib.readDataFromPropertyFile("DbUser") ,flib.readDataFromPropertyFile("Dbpwd"));

ResultSet result = con.createStatement().executeQuery("Select * from project");
while(result.next()) {
	if(result.getString(4).equals(projectName)) {
		flag=true;
		break;
	}
}

con.close();
Assert.assertTrue(flag,"Project in DB is not verified");
}
@Test(dependsOnMethods ="createProjectTest")
public void createDuplicateProject() {
	given().contentType(ContentType.JSON).body(poj).when().post("http://49.249.29.4:8091/addProject")
	.then().assertThat().statusCode(409).log().all();
	
	
}



}