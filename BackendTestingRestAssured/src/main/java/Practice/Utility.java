package Practice;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Utility {
public String generateToken() {
	Response res = RestAssured.given()
	.when().post("URI/generateToken");
	res.then().log().all();
	
	String bearer=res.jsonPath().get("accessToken");
	return bearer;
}


public String auth() {
	//auth2---clientid,client secret,granttype,authentication url--take less than 30 min
	
	Response res = RestAssured.given().formParam("cid", "fgh").formParam("csec","cvghnj").formParam("gt","cfgh")
	.post("authentication url");
res.then().log().all();
	
	String auth2=res.jsonPath().get("accessToken");
	return auth2;
	
	
}
}
