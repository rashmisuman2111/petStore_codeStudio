package api.testScripts;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;
import static io.restassured.RestAssured.*;
import api.endpoints.Routes;
import io.restassured.response.Response;

public class Prac1 {
	
	@Test
	public void GetSingleUser_BDDStyle()
	{
		given().spec(requestSpecification)
		
		.when()
			.get("https://reqres.in/api/users/2")
		
		.then()
			.statusCode(200)
			.statusLine("HTTP/1.1 200 OK");
	}

}
