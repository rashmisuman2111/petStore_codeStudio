package practice;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
//https://api.openweathermap.org/data/2.5/weather?q={city name}&appid={API key}
//78c68dd4ed4e89f52a84ef6408ca04ff
public class ApiKeyAuth {
	@Test
	public void ApiKeyAuthentication() {
		RequestSpecification reqSpecs = RestAssured.given();
		reqSpecs.baseUri("https://api.openweathermap.org");
		reqSpecs.basePath("/data/2.5/weather");
		reqSpecs.queryParam("q","bokaro").queryParam("appid","2709a1eeee61d4353382ff74c607711a");
		Response response = reqSpecs.get();
		System.out.println(response.statusCode());
		
	}

}
