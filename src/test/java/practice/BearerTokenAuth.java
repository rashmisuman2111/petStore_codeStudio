package practice;

import java.util.Random;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
//https://gorest.co.in/public/v2/users
public class BearerTokenAuth {
	
	@Test
	public void bearertoken() {
		RequestSpecification reqspecs = RestAssured.given();
		reqspecs.baseUri("https://gorest.co.in");
		reqspecs.basePath("/public/v2/users");
		int random = new Random().nextInt(100);
		
		JSONObject paybody = new JSONObject();
		paybody.put("name", "rashmi12");
		paybody.put("email", "rashmi"+random+"@gmail.com");
		paybody.put("gender", "female");
		paybody.put("status", "active");
		String bearer ="Bearer aa5f0e88d080395fd18f1bd85367cf98d578460f02cdb195ed317fd0a5f9bc41";
		
		reqspecs.headers("Authorization", bearer).contentType(ContentType.JSON).body(paybody.toString());
		Response response = reqspecs.post();
		System.out.println(response.statusCode());
		Assert.assertEquals(response.statusCode(), 201);
		
		
	}

}
