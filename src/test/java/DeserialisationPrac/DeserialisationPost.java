package DeserialisationPrac;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;



import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;


public class DeserialisationPost {
	@Test
	public void createUser() {
		
		RequestSpecification reqSpecs = RestAssured.given();
		reqSpecs.baseUri("https://reqres.in");
		reqSpecs.basePath("/api/users");
		
		JSONObject jb = new JSONObject();
		jb.put("name", "morpheus");
		jb.put("job", "leader");
		
		Response response = reqSpecs.body(jb.toString()).contentType(ContentType.JSON).post();
		ResponseBody responseBody = response.getBody();
		DeserialisationObject	obj=responseBody.as(DeserialisationObject.class);
		Assert.assertEquals(obj.name, "morpheus","name mismatch");
		Assert.assertEquals(obj.job, "leader","job mismatch");
		
		
	}

}
