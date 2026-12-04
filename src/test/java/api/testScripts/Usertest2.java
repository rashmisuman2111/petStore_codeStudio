package api.testScripts;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.AssertJUnit;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.Routes;
import api.endpoints.UserReqCreation;
import api.endpoints.UserReqCreation2;
import api.payloads.UserPayload;
import io.restassured.response.Response;

public class Usertest2 {
	Faker faker;
	UserPayload userPayload;
	public static Logger logger;
	

	@BeforeClass
	public void datageneration() {
		
		faker= new Faker();
		userPayload= new UserPayload();
		
		userPayload.setEmail(faker.internet().safeEmailAddress());
		// Generates a safe, positive random integer between 1000 and 99999
		userPayload.setId(faker.number().numberBetween(1000, 99999));
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setUsername(faker.name().username());
		 userPayload.setPhone(faker.number().digits(10)); 
		 userPayload.setPassword(faker.internet().password(5,10));
		// CHANGE THIS LINE INSIDE YOUR @BeforeClass METHOD:
		logger = LogManager.getLogger(Usertest2.class);
		
	}
	@Test(priority =1)
	public void testCreateUser() {
	Response response =UserReqCreation2.postUser(userPayload);
	response.then().log().all();
	System.out.println("-----create user----");
	System.out.println(userPayload.getUsername());
	
	Assert.assertEquals( 200,response.statusCode());
		logger.info("Create user");
		
	}
	
	@Test(priority =2)
	public void testGetUser() {
	Response response =UserReqCreation2.getUser(this.userPayload.getUsername());
	response.then().log().all();
	System.out.println("-----get user-----");
	System.out.println(userPayload.getUsername());
	System.out.println("--------"+Routes.get_url);
	Assert.assertEquals( 200,response.statusCode());
	logger.info("Get user");
	}
	
	@Test(priority =3)
	public void testUpdateUser() {
	    userPayload.setPhone(faker.number().digits(10)); 
	    Response response =UserReqCreation2.updateUser(this.userPayload.getUsername(),userPayload);
	response.then().log().all();
	System.out.println("-----update user-----");
	System.out.println(this.userPayload.getUsername());
	System.out.println(response.getBody().asPrettyString().toString());
	System.out.println("--------"+Routes.put_url);
	Assert.assertEquals( 200,response.statusCode());
	System.out.println("--------"+Routes.put_url);
	logger.info("Update user");
	}
	@Test(priority =4)
	public void testDeleteUser() {
	Response response =UserReqCreation2.deleteUser(this.userPayload.getUsername());
	response.then().log().all();
	System.out.println("-----delete user-----");
	System.out.println(userPayload.getUsername());
	System.out.println("--------"+Routes.delete_url);
	Assert.assertEquals( 200,response.statusCode());
	logger.info("delete user");
	}

}


