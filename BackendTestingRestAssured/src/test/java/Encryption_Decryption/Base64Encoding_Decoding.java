package Encryption_Decryption;

import java.util.Base64;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class Base64Encoding_Decoding {

/*base64 -- one of the encoding decoding technique in java
 * client(data)-------->server---so i have to encode this(ascii character)---sent through http 
 * from server they decode this data and process it
 * from server again encode the data and send it to client
 * 	
 */
	
	
@Test
public void sampleTest() {
	String ecred = new String(Base64.getEncoder().encode("rmgyantra:rmgy@9999".getBytes()));
	System.out.println("EncryptedData:=>"+ ecred);
	
	String dcred = new String(Base64.getDecoder().decode("cm1neWFudHJhOnJtZ3lAOTk5OQ==".getBytes()));
	System.out.println("DecryptedData"+ dcred);
}

@Test
public void sampleTest1() {
	given().auth().preemptive().basic("rmgyantra", "rmgy@9999").log().all()//ill get encrypted datain header
	.when().get("http://49.249.29.4:8091/projects")
	.then().log().all();
	
}
	
	
	
	//
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
