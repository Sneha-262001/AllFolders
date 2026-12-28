package com.ninza.hrm.api.generic;

import java.util.List;

import com.jayway.jsonpath.JsonPath;

import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

public class JsonUtils {
public String getDataOnJsonPath(Response res,String jsonXpath) {
	List<Object> list = JsonPath.read(res.asString(), jsonXpath);
	return list.get(0).toString();
	
	
}


public boolean verifydataOnJsonPath(Response res,String jsonXpath,String expData) {
	
	List<String> list=JsonPath.read(res.asString(),jsonXpath);
	boolean flag=false;
	for(String str:list) {
		if(str.equals(expData)) {
			System.out.println(expData+" is available");
			flag=true;
		}
		else {
			System.out.println(expData+"not avialable");
		}
		
	}
	return flag;
	
	
}
public String getDataOnXpathPath(Response res,String xmlXpath) {
	return res.xmlPath().get(xmlXpath);
	
	
	
	
}

public String getAccessToken() {
	Response res=given().formParam("client_id","ninza-client")
			.formParam("client_secret", "")
			.formParam("grant_type", "client_credentials")
			.when().post("http://49.249.29.4:8180/auth/realms/ninza/protocol/openid-connect/token");
	res.then().log().all();
	
	 return res.jsonPath().get("access_token");
	
	
}




}
