package ResponseValidation;

import org.hamcrest.Matcher;
import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.concurrent.TimeUnit;

public class VerifyResponse {
	@Test
	public void headerverification(){
		Response res = given().get("http://49.249.29.4:8091/projects");
		res.then().log().all();
		res.then().assertThat().contentType(ContentType.JSON);
		res.then().assertThat().statusLine("HTTP/1.1 200 ");
		res.then().assertThat().statusCode(200);
		res.then().assertThat().header("Transfer-Encoding", "chunked");
		
	}
	
	@Test
	public void  verifyResponseTime() {
		
		Response res = given().get("http://49.249.29.4:8091/projects");
		res.then().log().all();
		long time = res.time();//in milli seconds
		long time1 = res.timeIn(TimeUnit.SECONDS);
		System.out.println(time1);
		res.then().assertThat().time(Matchers.lessThan(900l));
		
		res.then().assertThat().time(Matchers.greaterThan(300l));
		res.then().assertThat().time(Matchers.both(Matchers.lessThan(900l)).and(Matchers.lessThan(900l)));
	}
	
	//response contains payload --- specific to business
	//json path is used to traverse to the different keys in response 
	//json xpath--- navigate to specific key based on condition
	@Test
	public void verifyresponsewithJsonPath() {
		Response res = given().get("http://49.249.29.4:8091/projects-paginated");
		res.then().log().all();
int data = res.jsonPath().get("numberOfElements");//dot is not required
		System.out.println(data);
		
		 boolean data1=res.jsonPath().get("pageable.sort.unsorted");
		 System.out.println(data1);
		 
		 
		String data2= res.jsonPath().get("content[0].projectId");
		System.out.println(data2);
		
		Assert.assertEquals(data1,true);
		System.out.println("Assert passed");
		
//	res.jsonPath().get("")
		
		res.then().assertThat().body("numberOfElements",Matchers.greaterThan(10));
			
	}

}
