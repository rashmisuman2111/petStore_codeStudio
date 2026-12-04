package practice;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
//https://httpbin.org/basic-auth/rashmi/rashmi
public class BasicAndDigestAuth {
	@Test
	public void BasicAuth() {
		
		RequestSpecification reqSpecs = RestAssured.given();
		reqSpecs.baseUri("https://httpbin.org");
		reqSpecs.basePath("/basic-auth/rashmi/rashmi");
		
		
		Response response = reqSpecs.auth().basic("rashmi", "rashmi").get();
		String body = response.getBody().asString();
		System.out.println(body);
		Assert.assertEquals(response.statusCode(),200,"statuscode is NOT 200");
		
		
		
	}
	@Test
	public void DigestAuth() {
		//https://httpbin.org/digest-auth/undefined/rashmi/rashmi
		RequestSpecification reqSpecs = RestAssured.given();
		reqSpecs.baseUri("https://httpbin.org");
		reqSpecs.basePath("digest-auth/undefined/rashmi/rashmi");
		
		
		Response response = reqSpecs.auth().basic("rashmi", "rashmi").get();
		String body = response.getBody().asString();
		System.out.println(body);
		Assert.assertEquals(response.statusCode(),200,"statuscode is NOT 200");
		
		
	}
	
	

}
