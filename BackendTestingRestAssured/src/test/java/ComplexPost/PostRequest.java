package ComplexPost;
//we can send it in 4 ways i.e through jsonobj,hashmap,(support simple request)
//json files,pojo class(support complex but with json file it is difficult to handle dynamic request)

import java.io.File;
import java.util.HashMap;
import java.util.Random;

import org.testng.annotations.Test;

import POJOclassUtility.ProjectPojo;
import io.restassured.http.ContentType;

import static  io.restassured.RestAssured.*;

public class PostRequest {

	
	@Test
	public void postWithmap() {
		HashMap<String, Object> map =new HashMap<>();
		map.put("createdBy","Orange123");
		map.put("projectName","Abc123@sdfgh");
		
		map.put("status","created");
		map.put("teamSize",0);
		
		
		given().contentType(ContentType.JSON).body(map).when().post("http://49.249.29.4:8091/addProject")
		.then().log().all();
	}

@Test
public void postwithjsonfile() {
	File f=new File("./project.json");
	given().contentType(ContentType.JSON).body(f).when().post("http://49.249.29.4:8091/addProject")
	.then().log().all();
	
}

@Test
public void postwithpojo() {
	Random random=new Random();
	int ranNum = random.nextInt(5000);
	
	ProjectPojo poj=new ProjectPojo("Abgch"+ranNum,"created","fghnj",0);
	given().contentType(ContentType.JSON).body(poj).when().post("http://49.249.29.4:8091/addProject")
	.then(). assertThat().statusCode(201).log().all();
}

}
