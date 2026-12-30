package Concepts;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;

public class SchemaValidation {
@Test
public void schema() {
	Response res = RestAssured.given().get("https://jsonplaceholder.typicode.com/posts/1");
	res.then().body(JsonSchemaValidator.matchesJsonSchema(new File("C:\\Users\\User\\Documents\\schema.json")));
	
	
	
}
}
