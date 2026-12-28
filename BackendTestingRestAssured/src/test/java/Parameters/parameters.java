package Parameters;
//we have 4 types of parameters i.e 
//1. Query parameter---always in key value pair format, it is used to send data to the server, it is appended to the url after ? and multiple query parameters are separated by &. It is used to filter the data from the server. It is used in GET request only.
//2. Path parameter----starting from slash after base url, it is used to send data to the server, it is used to identify a specific resource from the server. It is used in GET, PUT, DELETE request only. It is not used in POST request.
//3. Form parameter--- it is used to send data to the server, it is used in POST request only, it is used to send data in key value pair format, it is used to send data in the body of the request, it is used to send data in the form of form-data or x-www-form-urlencoded. It is used in POST request only.
//4. param parameters
//anything in {} is path parameter
//query is used to filter /search---- attached to uri ---so they can hack
//

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class parameters {
	
	String baseURI = "http://49.249.29.4:8091/";
@Test
public void pathParameters() {
	given()
	.pathParam("projectId", "NH_PROJ_474")
	.when().get(baseURI+"project/{projectId}").then().log().all();
}

@Test
public void queryParameters() {
	given()
	.queryParam("teamSize",10)
	.when().get(baseURI+"project").then().log().all();
}

@Test
public void formParameters() {//this is not possible bcoz in swagger it is not mentioned as form 
	given()
	.contentType(ContentType.JSON)
	.formParam("createdBy", "banana")
	.formParam("projectName", "banana123")
	.formParam("status", "created")
	.formParam("teamSize",10)
	.when().post(baseURI+"addProject").then().log().all();
}
	
}
//param --along with post---form
//param--along with get---query

