package practice;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;



///Users/rashmisuman/eclipse-workspace/petstore/src/test/resources/testData/Sangeet_Curriculum.txt

public class FileAndImageUpload {
	@Test
	public void uploadFile() {
		
		File files = new File(".//src/test/resources/testData/Sangeet_Curriculum.txt");
		RequestSpecification reqSpec = RestAssured.given();
		reqSpec.baseUri("https://httpbin.org/post");
		reqSpec.multiPart("file",files);
		Response response = reqSpec.post();
		response.prettyPrint();
		
		
		
	}
	@Test
public void uploadImage() {
		
		File image = new File(".//src/test/resources/testData/ru.jpg");
		RequestSpecification reqSpec = RestAssured.given();
		reqSpec.baseUri("https://petstore.swagger.io/v2/pet/1/uploadImage");
		reqSpec.multiPart("file",image);
		Response response = reqSpec.post();
		response.prettyPrint();
		
		
		
	}

}
