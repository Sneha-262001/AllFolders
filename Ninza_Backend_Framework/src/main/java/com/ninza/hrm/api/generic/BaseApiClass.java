package com.ninza.hrm.api.generic;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class BaseApiClass {
@BeforeSuite
public void configBs() {
	//connect to datatbase
	RequestSpecBuilder builder=new RequestSpecBuilder();
	builder.setContentType(ContentType.JSON);
	builder.addHeader("","");
	RequestSpecification specObj=builder.build();
	
	
	ResponseSpecBuilder resbuilder=new ResponseSpecBuilder();
	resbuilder.expectContentType(ContentType.JSON);
	ResponseSpecification resobj=resbuilder.build();
}
@AfterSuite
public void configAS() {
	//close connection
	
}




}
