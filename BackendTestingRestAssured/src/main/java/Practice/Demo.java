package Practice;

import org.hamcrest.Matcher;
import org.hamcrest.Matchers;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;



import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;

import static  io.restassured.RestAssured.*;

import java.io.File;
//HTTP/1.1 201 Created
public class Demo {
@Test
public void sample() {
	JSONObject json=new JSONObject();
	json.put("createdBy", "dfgbhn");//put is non static

Response res = given().body(json.toJSONString()).contentType(ContentType.JSON)
.when().post("URI+EP");
res.then().statusCode(201).and().statusLine("HTTP").body("projectId", Matchers.equalTo("fgh"))
.header("Accept", "application/json")
.time(Matchers.lessThan(3000L))
//particular resposne matching the schema or not we have tpo check
//all keys coming in response or not 
//add json schema validator
.body(JsonSchemaValidator.matchesJsonSchema(new File("path")))
.contentType(ContentType.JSON)
.log().all();
String pid = res.jsonPath().get("projectId");
	

given().when().get("URI+pid");
	
}
}
