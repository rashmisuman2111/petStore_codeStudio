package practice;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ValidateResponseHeaders {
	
	
	
	@Test
	public  void getSingleUser() {
		
		RequestSpecification reqspecs = RestAssured.given();
		reqspecs.baseUri("https://reqres.in/");
		reqspecs.basePath("/api/users/2");
		
		Response response = reqspecs.get();
		// 1. getHeader
		String contentType =response.getHeader("Content-Type");
		System.out.println(contentType);
		
		//getHeaders
		Headers headers = response.getHeaders();
		for( Header hn:headers) {
			
			System.out.println("key-->"+hn.getName()+"---> value"+hn.getValue());
		}
		Assert.assertEquals(contentType, "application/json; charset=utf-8","content-type mismatch");
		
	
		
	}

}
