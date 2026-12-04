package api.endpoints;
import static io.restassured.RestAssured.*;

import api.payloads.UserPayload;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserReqCreation {
	
	public static Response postUser(UserPayload payload)
	{
		Response	response =given().accept(ContentType.JSON)
		.contentType(ContentType.JSON)
		.body(payload).when().post(Routes.post_url);
		return response;
	}
	
	public static Response getUser(String username)
	{
		Response	response =given().accept(ContentType.JSON)
		.pathParam("username", username)
		.when().get(Routes.get_url);
		return response;
	}
	
	public static Response updateUser(String username,UserPayload payload)
	{
		Response	response =given().accept(ContentType.JSON)
		.contentType(ContentType.JSON).pathParam("username", username).body(payload)
		.when().put(Routes.put_url);
		return response;
	}
	
	public static Response deleteUser(String username)
	{
		Response	response =given().accept(ContentType.JSON)
		.pathParam("username", username)
		.when().delete(Routes.delete_url);
		return response;
	}
}
