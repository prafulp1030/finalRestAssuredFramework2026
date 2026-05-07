package Test;

import java.util.List;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Demo3 {

	
	public static void main(String[] args) {
		
		Response response = RestAssured.given().get("https://fakestoreapi.com/carts");
		
		String dt = response.jsonPath().getString("[0].date");
		System.out.println(dt);
		
		
		//If id 1 present capture there date
		List<String> a  = response.jsonPath().get("findAll{it.id == 1 }.date");
		System.out.println(a);
		
		System.out.println(response.then().log().body());
		
		//capture id 1 is present capture all product quantity
		
		List<Long> listQuantity = response.jsonPath().get("find{it.id == 1}.products.findAll{ it }.quantity");
		System.out.println(listQuantity);
		
		
		
		
		//if id=1 and productId3 is present capture quantity
		int product = response.jsonPath().get("find{it.id == 1}.products.find{it.productId == 3}.quantity");
		
		System.out.println(product);
	}
	
}
