package api.endpoints;
import static io.restassured.RestAssured.*;

import java.util.ResourceBundle;

import api.payloads.UserPayload;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserReqCreation2 {
	
	static ResourceBundle getURL() {// load properties file
		ResourceBundle routes= ResourceBundle.getBundle("Routes");
		return routes;
	}
	
	public static Response postUser(UserPayload payload)
	{ String post_url = getURL().getString("post_url");
		Response	response =given().accept(ContentType.JSON)
		.contentType(ContentType.JSON)
		.body(payload).when().post(post_url);
		return response;
	}
	
	public static Response getUser(String username)
	{ String get_url = getURL().getString("get_url");
		Response	response =given().accept(ContentType.JSON)
		.pathParam("username", username)
		.when().get(get_url);
		return response;
	}
	
	public static Response updateUser(String username,UserPayload payload)
	{ String put_url = getURL().getString("put_url");
		Response	response =given().accept(ContentType.JSON)
		.contentType(ContentType.JSON).pathParam("username", username).body(payload)
		.when().put(put_url);
		return response;
	}
	
	public static Response deleteUser(String username)
	{ String delete_url = getURL().getString("delete_url");
		Response	response =given().accept(ContentType.JSON)
		.pathParam("username", username)
		.when().delete(delete_url);
		return response;
	}
}
