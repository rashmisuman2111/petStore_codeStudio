package practice;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

public class QueryParam {
	
	@Test
	public void filterData() {
		RequestSpecification reqSpecs = RestAssured.given();
		reqSpecs.baseUri("https://reqres.in");
		reqSpecs.basePath("/api/users");
		reqSpecs.queryParam("page", 2);
		
		Response response = reqSpecs.get();
		String body = response.getBody().asString();
		System.out.println(body);
		JsonPath jsonpathview = response.jsonPath();
		String st= jsonpathview.get("data[0].first_name");
		System.out.println(st);
		Assert.assertEquals(st, "Michael", "name mismatch");
		
		
		
		
		
		
	}

}
