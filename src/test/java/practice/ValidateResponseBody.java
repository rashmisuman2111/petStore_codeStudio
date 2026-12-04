package practice;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;

// https://reqres.in/api/users?page=2
public class ValidateResponseBody {
	
	
	@Test
	public void userValidateBody() {
		
		RequestSpecification reqSpecs = RestAssured.given();
		reqSpecs.baseUri("https://reqres.in");
		reqSpecs.basePath("/api/users?page=2");
        Response response=reqSpecs.get();
        ResponseBody respBody = response.getBody();
        String st = respBody.asString();
        System.out.println(st);
        JsonPath jt = respBody.jsonPath();
        String val = jt.get("data[0].first_name");
        System.out.println(val);
		
		
		
		
	}

}
