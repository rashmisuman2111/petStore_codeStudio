package api.testScripts;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.Routes;
import api.endpoints.UserReqCreation;
import api.payloads.UserPayload;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class UserTestDD {
	
	@Test(priority =1,dataProvider ="AllData",dataProviderClass =DataProviders.class)
	public void testCreateUser(String userId, String userName , String fname, String lname, String phone, String emailId , String passWord,String userStatus) {
		UserPayload userPayload = new UserPayload();
		userPayload.setId(Integer.parseInt(userId));
		userPayload.setEmail(emailId);
		userPayload.setFirstName(lname);
		userPayload.setLastName(lname);
		userPayload.setPassword(passWord);
		userPayload.setPhone(phone);
		userPayload.setUsername(userName);
		userPayload.setUserStatus(Integer.parseInt(userStatus));
	Response response =UserReqCreation.postUser(userPayload);
	response.then().log().all();
	System.out.println("-----create user----");
	System.out.println(response.getBody().asPrettyString().toString());

	AssertJUnit.assertEquals(response.statusCode(), 200);
		
		
	}
	
	@Test(priority =3 ,enabled=true,dataProvider ="usernameData",dataProviderClass =DataProviders.class)
	public void testGetUser(String userName) {
		UserPayload userPayload = new UserPayload();
		if (userName == null || userName.trim().isEmpty()) return;
		
	Response response =UserReqCreation.getUser(userName);
	response.then().log().all();
	System.out.println("-----get user-----");
	System.out.println(response.getBody().asPrettyString().toString());

	AssertJUnit.assertEquals(response.statusCode(), 200);
	
	}
	
	@Test(priority =2 ,enabled=true,dataProvider ="AllData",dataProviderClass =DataProviders.class)
	public void testUpdateUser(String userId, String username, String fname, String lname, String emailId, String passWord, String phone, String userStatus) {
		UserPayload userPayload = new UserPayload();
		// ✅ 1. Parse your ID into an integer
		int parsedId = Integer.parseInt(userId);
	    
	    // ✅ 2. Set userStatus to match your ID value as requested
	    userPayload.setId(parsedId);
	    userPayload.setUserStatus(parsedId); 
	    
	    // ✅ 3. Populate all other profile fields so they don't get wiped out as null
	    userPayload.setUsername(username);
	    userPayload.setFirstName(fname);
	    userPayload.setLastName(lname);
	    userPayload.setEmail(emailId);
	    userPayload.setPassword(passWord);
	    userPayload.setPhone(phone);
	Response response =UserReqCreation.updateUser(username,userPayload);
	response.then().log().all();
	System.out.println("-----update user-----");
	System.out.println(response.getBody().asPrettyString().toString());
	AssertJUnit.assertEquals(response.statusCode(), 200);
	
	}
	@Test(priority =4 ,enabled=false,dataProvider ="usernameData",dataProviderClass =DataProviders.class)
	public void testDeleteUser(String userName) {
		UserPayload userPayload = new UserPayload();
		if (userName == null || userName.trim().isEmpty()) return;
	Response response =UserReqCreation.deleteUser(userName);
	response.then().log().all();
	System.out.println("-----delete user-----");
	AssertJUnit.assertEquals(response.statusCode(), 200);
	
	}

}
