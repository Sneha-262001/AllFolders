package Concepts;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class GraphQL {

	@Test
	public void createData() {


		String query = "mutation { createPost(input: { title: \"Learning GraphQL\", body: \"Practising GraphQL using Rest Assured\" }) { id title body } }";

		Map<String, String> requestBody = new HashMap<>();
		requestBody.put("query", query);

		RestAssured.given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(requestBody)
		.when()
		.post("https://graphqlzero.almansi.me/api")
		.then()
		.log().all();



	}



	@Test
	public void getData() {
		//	String query="query { country(code: \"IN\") { name capital currency emoji } }";
		String query = "query { country(code: \"IN\") { name capital currency emoji } }";

		Map<String, String> requestBody = new HashMap<>();
		requestBody.put("query", query);
		RestAssured.given().contentType(ContentType.JSON).body(requestBody).post("https://countries.trevorblades.com/")
		.then().log().all();
	}
	@Test
	public void updateData() {

		String query = "mutation { updatePost(id: 1, input: { title: \"Updated GraphQL Post\", body: \"Learning update operation\" }) { id title body } }";

		Map<String, String> requestBody = new HashMap<>();
		requestBody.put("query", query);

		RestAssured.given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(requestBody)
		.when()
		.post("https://graphqlzero.almansi.me/api")
		.then()
		.log().all();


	}




	@Test
	public void deleteData() {

		String query = "mutation { deletePost(id: 1) }";

		Map<String, String> requestBody = new HashMap<>();
		requestBody.put("query", query);

		RestAssured.given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(requestBody)
		.when()
		.post("https://graphqlzero.almansi.me/api")
		.then()
		.log().all();

	}

}
