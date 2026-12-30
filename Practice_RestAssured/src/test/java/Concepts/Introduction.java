package Concepts;
/*BACKEND TESTING:
 * testing the application without ui / testing the application's business layer and database layer
 *So whatever the application we are using today are all cmmunicating with the api  
*Frontend-- with ui/slower/performance is difficult/end-end is easy/usability compatability,adhoc are easy
 * backend--without ui/faster/performance is easy/end-end is difficult/usability compatability,adhoc are difficult
 * we have diff tools for backend testing
 * 1. headless opensourec tools---restassured,karate,express,requestor
 * 2. ui based open source tools---postman,soap ui,rest client
 * 3.commercial tools--- fireflink,katalon,cypress,tosco
 * RESTASSURED:OPEN SOURCE JAVA BASED LIBRARY FOR TESTING REST API'S
 * WHY RESTASSURED:
 * 1. it is open source and free and headless client for testing rest api's
 * 2. it is java based library so it can integrate with any java based framework like testng,junit,cucumber,serenity etc
 * 3. it is easy to use and understand
 * 4.it has different methods to validate the response like jsonpath,xmlpath,hamcrest matchers etc
 * 5.supports different authentication methods like basic auth,digest auth,oauth1,oauth2 etc
 * 6.supports bdd style of testing
 * 
 * 	PREREQUISITES:
 * IDE,MAVEN,TESTNG,API TEST CASES,DEPENDENCIES.
 */

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Introduction {
@Test
public void intro() {
	Response res = RestAssured.get("http://49.249.29.4:8091/projects");
	res.prettyPeek();
	System.out.println("This is backend testing");
	
}
}