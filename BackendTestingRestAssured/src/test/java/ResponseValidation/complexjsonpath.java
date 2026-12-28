package ResponseValidation;


import org.testng.Assert;
import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.List;

public class complexjsonpath {
@Test
public void complexJsonPath() {
	Response res = given().get("http://49.249.29.4:8091/projects-paginated");
//	res.then().log().all();
List<String> ls=	JsonPath.read(res.asString(),"content[*].projectName");
System.out.println(ls);
	for(String data :ls) {
		System.out.println(data);
	}
}


@Test
public void captureFirstProjectname() {
	Response res = given().get("http://49.249.29.4:8091/projects-paginated");
	List<String> ls=	JsonPath.read(res.asString(), "content[?(@.projectName=='ABB_99')].projectId");
	String actual = ls.get(0);
//	System.out.println(ls.get(0));
	
	Assert.assertEquals(actual, "NH_PROJ_441");
}
}
