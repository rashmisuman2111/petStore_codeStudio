package practice;
import io.restassured.RestAssured;
import io.restassured.config.LogConfig;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoggingPrac {
	  Logger logger = LogManager.getLogger(LoggingPrac.class);
	@BeforeClass
	public void setup() {
	    logger.info("=== [EXECUTION] Executing @BeforeClass Setup Hooks ===");
	    RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
	}

	

	@Test(priority =1)
	public void petStore() {
		given().log().all()
		.when().get("https://petstore.swagger.io/v2/user/rashmisuman")
		.then().statusCode(200);
		logger.info("test1 started");
	}
	
	@Test(priority =2)
	public void petStore1() {
		given().log().uri()
		.log().body()
		.when().get("https://petstore.swagger.io/v2/user/rashmisuman")
		.then().statusCode(200);
	}
	
	@Test(priority =3)
	public void petStore3() {
		given()
		.when().get("https://petstore.swagger.io/v2/user/rashmisuman")
		.then().log().all().statusCode(200);
	}
	
	@Test(priority =4)
	public void petStore4() {
		given()
		.when().get("https://petstore.swagger.io/v2/user/rashmisuman")
		.then().log().all().statusCode(200);
	}
	
	@Test(priority =5)
	public void petStore5() {
		System.out.println("-----------5th----------");
		given()
		.when().get("https://petstore.swagger.io/v2/user/rashmisuman")
		.then().log().ifValidationFails()
		.statusCode(200);
	}
	@Test(priority =6)
	public void petStore6() {
		
		
		System.out.println("-----------6th----------");

		given()	
		.when().get("https://petstore.swagger.io/v2/user/rashmisuman").
		then()
		.statusCode(200);
	}
}
