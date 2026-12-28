package Authentication;
/*Authentication--who are u
 * Authorization----what u can do
 * we have 4 types of authentication i.e basic auth,bearer token,0auth2.0,oauth1.0
 * basic auth--we have 2 types i.e digestive auth and pre emptive auth
 * the un and pwd is sent with http request in encoded format i.e it is hidden
 * digestive auth is more secure than basic---un and pwd is encoded+encrypted using md5 protocol(algorithm)
 * pre emptive auth ---un and pwd is not encrypted or encoded, it is sent in plain text format
 * --server doesnt require any additional tools to decode it, it is less secure than digestive auth
 */

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class TypesOfAuthentication {
@Test
public void basicAuth() {
	given().auth().basic("rmgyantra", "rmgy@9999")
	.when().get("http://49.249.29.5:8091/login")
	.then().log().all();
}
@Test
public void digestiveAuth() {
	given().auth().digest("rmgyantra", "rmgy@9999").
	when().get("http://49.249.29.5:8091/login")
			.then().log().all();

}
@Test
public void preEmptiveAuth() {
	given().auth().preemptive().basic("rmgyantra", "rmgy@9999")
	.when().get("http://49.249.29.5:8091/login")
.then().log().all();


}
//in server we have developer settings where we can generate bearer token
//tokens will have expiry date ---
//at the time of execution of api we pass the token in header of api
//bearer token is more secure than basic auth
//the expiry is the disadvantage of bearer token, we have to generate new token after expiry




/*Oauth2.0
---we are going to create a client app to provide the token
*this app will give 3 information i.e client id,client secret,redirect url to generate token 
*while hitting the request we need to give client id and secret and redirect url to get the token
*every api generate new token everytime
*secure and simple
*/


/*Oauth1.0
 * 4 information---consumer id and secret,access token and secret
 * ex:pet name , fav colour, fav food, fav movie
 * complex 
 */
@Test
public void bearerToken() {
	//ninza hrm app--settings ---toekn
	given().auth().oauth2("7R6suS8o651V9Dzzv7_TMnleMJ0P5RNoFcj7slABgOqk7_0UEoI8SjIhFsLDbG0rWtXb1TIFjslkHvzWNy4oBTv4AlTMiRKFiC3b7JU8RH0XS7sDB7MupNmCpFwLlpD4rv042YVXh_IR5r5VQjflOnp2i_89MEhkilK3dkTQ4hoJQ")
	.log().all()
	.when().get("http://49.249.29.4:8091/projects")
	.then().log().all();
	
}
@Test
public void oauth2() {
	
//keycloack application
	//same but we give id and secret ---in form 




}

}