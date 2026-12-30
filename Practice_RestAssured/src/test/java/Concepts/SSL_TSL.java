package Concepts;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class SSL_TSL {
@Test
public void sslAndTsl() {
	JSONObject obj=new JSONObject();
	obj.put("city", "Bangalore");
	obj.put("country", "India");
	obj.put("email", "amul123@gmail.com");
	obj.put("firstName", "Amul");
	obj.put("gender", "MALE");
	obj.put("lastName", "Bandi");
	obj.put("password", "Amul@1233");
	obj.put("phone", 9876543210L);
	obj.put("state", "Mysore");
	obj.put("zoneId", "ALPHA");
	
	RestAssured.given().relaxedHTTPSValidation("SSL").body(obj).contentType(ContentType.JSON)
	.when().post("https://www.shoppersstack.com/shopping/shoppers")
	.then().log().all();
	
	//NoSuchAlgorithmException---when we give different protocol
	
	
	
	
}
}
