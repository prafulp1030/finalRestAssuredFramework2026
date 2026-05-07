package Test;

import java.util.List;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Demo4 {

	public static void main(String[] args) {

		Response response = RestAssured.given().get("https://api.escuelajs.co/api/v1/products");

		// if product id is 8 is present then capture their descriptions.
		
		String a = response.jsonPath().get("find{it.id==8}.description");
		System.out.println(a);
		
		
		// if product id is 8 is present then capture their category name
		
		String b = response.jsonPath().get("find{it.id==8}.category.name");
		System.out.println(b);
		
		// if product id is 8 is present then capture their price

		int c = response.jsonPath().get("find{it.id==8}.price");
		System.out.println(c);
		
		//if product id is 8 is present then capture their image links
		List<String> listImage = response.jsonPath().get("find{it.id==8}.images");
		System.out.println(listImage);

		//if product name is Clothes then capture there title
		//if Product name is Clothes, first is matching return their title
		
		String d = response.jsonPath().get("find{it.category.name == 'Clothes'}.title");
		System.out.println(d);
		
		//if Product name is Clothes, find all matching title
		
		List<String> e =response.jsonPath().get("findAll{it.category.name == 'Clothes'}.title");
		System.out.println(e);
		
		
		// product price is below 50 then capture all product title
		
		List<String> f = response.jsonPath().get("findAll{it.price <= 50 }.title");
		System.out.println(f);
		
		

		
		
		
		//System.out.println(response.then().log().body());
		
	}

}
