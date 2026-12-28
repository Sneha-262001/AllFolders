package com.ninza.hrm.api.generic;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class SpecBuilderTest {
	public RequestSpecification spec;
	public ResponseSpecification rspec;

	@Test
	public void sampletest() {
		
		RequestSpecBuilder reqSpec=new RequestSpecBuilder();
		reqSpec.setBaseUri("http://49.249.29.4:8091")
		.setAuth(basic("username", "password"))
		.setContentType(ContentType.JSON);
		spec=reqSpec.build();
		
		
		
		
		ResponseSpecBuilder resSpec=new ResponseSpecBuilder();
		resSpec.expectContentType(ContentType.JSON);
		rspec=resSpec.build();
		given().spec(spec).when().get("/projects")
		.then().spec(rspec).log().all();
	}
	
	
}
