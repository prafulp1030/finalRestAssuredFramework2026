package Test;

import java.util.List;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Demo2 {

	public static void main(String[] args) {
		
		Response response = RestAssured.given().get("https://api.fake-rest.refine.dev/posts");
		
		//capture id 3:: capture url 
		List<String> url = response.jsonPath().get("findAll{it.id == 3}.image[0].url");
		System.out.println(url);
		
	}

}
