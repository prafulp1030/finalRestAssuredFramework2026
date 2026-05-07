package Test;

import java.util.List;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import utils.JsonPath;

public class Demo6 {

	public static void main(String[] args) {
		
		Response response = RestAssured.given().get("http://localhost:3000/products");
		
		//If user firstname is Heaven is present capture email id
		
		
		String a = response.jsonPath().get("users.find{it.firstName == 'Heaven'}.email");
		System.out.println(a);
		
		String a2 = JsonPath.find(response, "users", "it.firstName == 'Heaven'", "email");
		System.out.println(a2);
		
		
		//if user status is true capture their firstname
		String b = response.jsonPath().get("users.find{it.status == false}.firstName");
		System.out.println(b);
		
		
		//if user status is true capture all user firstname
		List<String> c = response.jsonPath().get("users.findAll{it.status == false}.firstName");
		System.out.println(c);
		
		
		//System.out.println(response.then().log().body());
		
		List<String> d = JsonPath.findAll(response, "users", "it.status == false", "firstName");
		System.out.println(d);
		
		
	}

}
