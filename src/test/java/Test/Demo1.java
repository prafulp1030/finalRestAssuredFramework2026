package Test;

import java.util.List;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Demo1 {

	public static void main(String[] args) {
		
		Response response = RestAssured
		.given()
		.get("http://localhost:3000/employees");
		
		System.out.println(response.then().log().body());

		
		//capture Kajal mobile number
		
		List<Long> listMobile = response.jsonPath().get("findAll{it.firstname == 'Kajal'}.mobilenumber");
		
		System.out.println(listMobile);
		
		
		//if employee city is pune capture there first name
		
		List<String> listFirstName = response.jsonPath().get("findAll{it.city == 'mumbai'}.firstname");
		
		System.out.println(listFirstName);
		
		
		
	}

}
