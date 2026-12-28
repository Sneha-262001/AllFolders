package CRUD;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Demo {
@Test
public void sampleGetRequest() {
	Response res = RestAssured.get("https://petstore.swagger.io/v2/pet");
	System.out.println(res.prettyPrint());//print response in human readable format
}
}
