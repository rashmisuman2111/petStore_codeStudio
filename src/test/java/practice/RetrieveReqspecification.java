package practice;

import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.specification.QueryableRequestSpecification;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.SpecificationQuerier;

public class RetrieveReqspecification {
	@Test
	public void queryReq() {
		JSONObject payload = new JSONObject();
		payload.put("name", "morpheus");
		payload.put("job", "leader");

		RequestSpecification reqSpecs = RestAssured.given();
				reqSpecs.baseUri("https://reqres.in")
				.basePath("/api/users")
				.contentType(ContentType.JSON).body(payload.toString()).header("rashHead","rashmi").header("rashHead2","suman").post();
				QueryableRequestSpecification query = SpecificationQuerier.query(reqSpecs);
			String  basepath=	query.getBasePath();
			String  baseuri=	query.getBaseUri();
			String  body=	query.getBody();
			System.out.println(basepath + " " + baseuri +" "+ body);
			Headers headers = query.getHeaders();
			for(Header h :headers) {
				System.out.println(h.getName() +"-->" + h.getValue());
			}
			
		
	}


}
