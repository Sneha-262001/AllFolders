package Concepts;

import org.hamcrest.Matchers;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.io.File;

public class Scripts {
@Test
public void createResource() {
	JSONObject obj=new JSONObject();
	obj.put("createdBy", "Manyatha");
	obj.put("projectName", "ManyathaTekPark1234");
	obj.put("status", "created");
	obj.put("teamSize", 0);
	Response res=given().contentType(ContentType.JSON).body(obj)
	.when().post("http://49.249.29.4:8091/addProject");
	res.then().log().all();
	String pId = res.jsonPath().get("projectId");
	
	//validations
	res.then().statusCode(201);
	res.then().statusLine("HTTP/1.1 201 ");
	res.then().body("status",Matchers.equalTo("created"));
	res.then().body(JsonSchemaValidator.matchesJsonSchema(new File("")));
	res.then().time(Matchers.lessThan(3000L));
	res.then().header("contentType", "application/json");
	res.then().contentType(ContentType.JSON);
	
	
	
	
	
	
	
	
	
	
	given().get("http://49.249.29.4:8091/projects/"+pId);
	
	
}

}
