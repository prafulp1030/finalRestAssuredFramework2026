package Test;

import java.util.List;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import utils.JsonPath;

public class Demo5 {

	public static void main(String[] args) {
		
		Response response = RestAssured.given().get("https://fakestoreapi.com/products");
		
		//If we first "category": "jewelery" then capture their title
		
		String a = response.jsonPath().get("find{it.category == 'jewelery'}.title");
		System.out.println(a);
		
		String a2 = JsonPath.find(response, null, "it.category == 'jewelery'", "title");
		System.out.println(a2);
		
		
		
		//If we all matching "category": "jewelery" title
		
		List<String> b = response.jsonPath().get("findAll{it.category == 'jewelery'}.title");
		System.out.println(b);
		
		
		List<String> c = JsonPath.findAll(response, null, "it.category == 'jewelery'", "title");
		System.out.println(c);
		
		
	}

}
