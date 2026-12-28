package CRUD;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class CRUDOperation {
@Test
public void getProject() {
	Response res = RestAssured.get("http://49.249.29.4:8091/projects");
//	res.prettyPeek();//gives along with header and status code
//	res.prettyPrint();//gives only response body
//	System.out.print(res.asString());//gives only response body in string format
	res.then().assertThat().statusCode(200);//assertion for status code
	res.then().log().all();//log all the details of response
	
	}

@Test
public void createProject() {
	JSONObject jobj = new JSONObject();
	jobj.put("createdBy", "Abcd");
	jobj.put("projectName", "Abcd123");
	jobj.put("status", "Created");
	jobj.put("teamSize", 0);
	
	RequestSpecification req = RestAssured.given();//given for preconditions
	req.contentType(ContentType.JSON);//content type is json
	req.body(jobj.toJSONString());
	req.post("http://49.249.29.4:8091/addProject").then().assertThat().statusCode(201).log().all();
	
	}

@Test
public void updateProject() {
	JSONObject jobj = new JSONObject();
	jobj.put("createdBy", "Abc");
	jobj.put("projectName", "Abc123");
	jobj.put("status", "Created");
	jobj.put("teamSize", 0);
	
	RequestSpecification req = RestAssured.given();//given for preconditions
	req.contentType(ContentType.JSON);//content type is json
	req.body(jobj.toJSONString());
	req.put("http://49.249.29.4:8091/project/NH_PROJ_317").then().assertThat().statusCode(200).log().all();
	
	}
@Test
public void update() {
	JSONObject jobj = new JSONObject();
	jobj.put("createdBy", "Abcdsfghjkl");
	jobj.put("projectName", "Abcdfxcghkjl123");
	jobj.put("status", "Created");
	jobj.put("teamSize", 0);
	Response response = RestAssured.given()
	        .contentType("application/json")
	        .body(jobj.toJSONString())
	.when()
	        .put("http://49.249.29.4:8091/project/NH_PROJ_317");

	response.prettyPrint();

	System.out.println("Status Code: " + response.getStatusCode());
	response.prettyPeek();
	//constraintviolationexception---occurs when we try to update the project name with the same name which is already present in the database
}

@Test
public void updatepatch() {
	JSONObject jobj = new JSONObject();
	jobj.put("createdBy", "Abcdsfghjklfdghjkljhgf");
	
	 Response res = RestAssured.given()
	        .contentType("application/json")
	        .body(jobj.toJSONString()).when().patch("http://49.249.29.4:8091/project/NH_PROJ_317");
	res.then().log().all();
}


@Test
public void deleteProject() {
	Response res = RestAssured.delete("http://49.249.29.4:8091/project/NH_PROJ_317");
	res.then().assertThat().statusCode(204).log().all();

}

}

