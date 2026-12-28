package CRUD;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class CRUDWithoutBDD {
	@Test
	public void getProject() {
		Response res = get("http://49.249.29.4:8091/projects");
		res.prettyPeek();
	}
	@Test
	public void createProject() {
		JSONObject jobj = new JSONObject();
		jobj.put("createdBy", "Abcdbnmvhjv");
		jobj.put("projectName", "Abcdbnvmcghfhmvn123");
		jobj.put("status", "Created");
		jobj.put("teamSize", 0);


		Response res = with().contentType("application/json").body(jobj.toJSONString()).post("http://49.249.29.4:8091/addProject");
		res.prettyPrint();


	}

	@Test
	public void updateProject() {
		JSONObject jobj = new JSONObject();
		jobj.put("createdBy", "Abcdbnmvhjv");
		jobj.put("projectName", "Abcdbnvmcghfhmvn1235678");
		jobj.put("status", "Created");
		jobj.put("teamSize", 0);


		Response res = with().contentType("application/json").body(jobj.toJSONString()).put("http://49.249.29:8091/project/NH_PROJ_319");
		res.prettyPrint();
	}

	@Test
	public void deleteProject() {
		Response res = delete("http://49.249.29:8091/project/NH_PROJ_319");
		res.prettyPrint();
	}
}