package client;

import java.util.Map;

import org.apache.logging.log4j.Logger;

import BaseApi.BaseApi;
import auth.AuthType;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import utils.LoggerUtils;
	
public class BaseClient {

	private static Logger logger = LoggerUtils.getLogger(BaseClient.class);
	
	
	public static Response post(AuthType authType, String requestPayload, String endpoint, int statusCode,String statusLine, long time )
	{
		logger.info("Executing Post Request Using Method chaining concept in Client Packages");
		
		return RestAssured
		.given()
			.spec(BaseApi.getRequestSpecification(authType))
			.body(requestPayload)
		.when()
			.post(endpoint)
		.then()
			.spec(BaseApi.getResponseSpecification(statusCode, statusLine, time))
			.extract()
			.response();
	
	}
	
	
	public static Response post(AuthType authType,Map<String, Object> pathParams, Map<String, Object> queryParam, String requestPayload, String endpoint, int statusCode,String statusLine, long time )
	{
		logger.info("Executing Post Request Using Method chaining concept in Client Packages");

		if(pathParams != null)
		{
			return RestAssured
			.given()
				.spec(BaseApi.getRequestSpecification(authType))
				.pathParams(pathParams)
				.body(requestPayload)
			.when()
				.post(endpoint)
			.then()
				.spec(BaseApi.getResponseSpecification(statusCode, statusLine, time))
				.extract()
				.response();
		
		}
		
		if(queryParam !=null)
		{
			return RestAssured
			.given()
				.spec(BaseApi.getRequestSpecification(authType))
				.queryParams(pathParams)
				.body(requestPayload)
			.when()
				.post(endpoint)
			.then()
				.spec(BaseApi.getResponseSpecification(statusCode, statusLine, time))
				.extract()
				.response();
		}
		
		
		return null;
	
	}
	
	
	
	public static Response get(AuthType authType, String endpoints)
	{
		
		logger.info("Executing get Request Using Method chaining concept in Client Packages");

		return RestAssured
		.given()
			.spec(BaseApi.getRequestSpecification(authType))
		.when()
			.get(endpoints)
		.then()
			.extract()
			.response();
	}
	
	
	public static Response get(AuthType authType, Map<String, Object> pathParams, Map<String, Object> queryParam, String endpoint)
	{
		logger.info("Executing get Request Using Method chaining concept in Client Packages");

		if(pathParams != null)
		{
			return RestAssured
			.given()
			.spec(BaseApi.getRequestSpecification(authType))
			.pathParams(pathParams)
			.get(endpoint)
			.then()
			.assertThat()
			.extract()
			.response();
			
		}
		
		
		if(queryParam !=null)
		{
			return RestAssured
			.given()
			.spec(BaseApi.getRequestSpecification(authType))
			.queryParams(queryParam)
			.get(endpoint)
			.then()
			.assertThat()
			.extract()
			.response();
			
		}
				
		
		return null;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
