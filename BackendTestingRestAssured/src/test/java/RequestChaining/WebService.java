package RequestChaining;
/*one app talking to other is called as web service
 * in a app all modules talk with the help of micro web servers
 * 
 */

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class WebService {
//to automate end-end scenario in microwebservice architecture
	@Test
	public void createOrderWithPayment() {
		//nimbbl documentation--->api reference--->api autorization--->generate token
	String	baseURI="https://api.nimbbl.tech/";
	System.out.println("Autorization post request");
	String accessKey="access_key_pKx7rWVgVpbXQvq2";
	String accessSecret="access_secret_DX3w55VKAkXbx7aB";
	
	String authorizationRequestBody="{\"access_key\":\""+accessKey+"\",\"access_secret\":\""+accessSecret+"\"}";
		Response authResponse = given().body(authorizationRequestBody)
		.contentType(ContentType.JSON)
		.post("api/v3/generate-token");
		authResponse.then().log().all();
		
		String barearToken = authResponse.jsonPath().get("token");
		
		System.out.println("Create order post request");
		
		
		
	}
}
