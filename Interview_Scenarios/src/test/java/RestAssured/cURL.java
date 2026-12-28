package RestAssured;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class cURL {
@Test
public void getInfo() {
Response res = given().get("https://ifsc.razorpay.com/HDFC0000001");
res.then().log().all();
String state = res.jsonPath().getString("STATE");
assertEquals(state,"MAHARASHTRA");

}
}
