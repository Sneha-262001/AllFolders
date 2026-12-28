
package Serializaton_Deserialization;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class Validations {

	@Test
	public void validateResponse() {

		given()
		.contentType("application/json")
		.body("{"
				+ "\"id\": 1,"
				+ "\"category\": {"
				+ "\"id\": 1,"
				+ "\"name\": \"Dog\""
				+ "},"
				+ "\"name\": \"doggie\","
				+ "\"photoUrls\": [\"string\"],"
				+ "\"tags\": [{"
				+ "\"id\": 3,"
				+ "\"name\": \"cat\""
				+ "}],"
				+ "\"status\": \"available\""
				+ "}")
		.when()
		.post("https://petstore.swagger.io/v2/pet")
		.then()
		.log().all()
		.statusCode(200)
		.body("id", equalTo(1))
		.body("name", equalTo("doggie"))
		.body("status", equalTo("available"));

		System.out.println("Response is validated");
	}
}
