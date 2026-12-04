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
import api.payloads.UserPayload;
import io.restassured.response.Response;

public class Usertest {
	Faker faker;
	UserPayload userPayload;
	public static Logger logger;
	

	@BeforeClass
	public void datageneration() {
		
		faker= new Faker();
		userPayload= new UserPayload();
		
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setUsername(faker.name().username());
		userPayload.setPhone(faker.phoneNumber().cellPhone());
		userPayload.setPassword(faker.internet().password(5,10));
		// CHANGE THIS LINE INSIDE YOUR @BeforeClass METHOD:
		logger = LogManager.getLogger(Usertest.class);
		
	}
	@Test(priority =1)
	public void testCreateUser() {
	Response response =UserReqCreation.postUser(userPayload);
	response.then().log().all();
	System.out.println("-----create user----");
	System.out.println(userPayload.getUsername());
	
	AssertJUnit.assertEquals(response.statusCode(), 200);
		logger.info("Create user");
		
	}
	
	@Test(priority =2)
	public void testGetUser() {
	Response response =UserReqCreation.getUser(this.userPayload.getUsername());
	response.then().log().all();
	System.out.println("-----get user-----");
	System.out.println(userPayload.getUsername());
	System.out.println("--------"+Routes.get_url);
	AssertJUnit.assertEquals(response.statusCode(), 200);
	logger.info("Get user");
	}
	
	@Test(priority =3)
	public void testUpdateUser() {
		userPayload.setPhone(faker.phoneNumber().cellPhone());
	Response response =UserReqCreation.updateUser(this.userPayload.getUsername(),userPayload);
	response.then().log().all();
	System.out.println("-----update user-----");
	System.out.println(this.userPayload.getUsername());
	System.out.println(response.getBody().asPrettyString().toString());
	System.out.println("--------"+Routes.put_url);
	AssertJUnit.assertEquals(response.statusCode(), 200);
	System.out.println("--------"+Routes.put_url);
	logger.info("Update user");
	}
	@Test(priority =4)
	public void testDeleteUser() {
	Response response =UserReqCreation.deleteUser(this.userPayload.getUsername());
	response.then().log().all();
	System.out.println("-----delete user-----");
	System.out.println(userPayload.getUsername());
	System.out.println("--------"+Routes.delete_url);
	AssertJUnit.assertEquals(response.statusCode(), 200);
	logger.info("delete user");
	}

}


