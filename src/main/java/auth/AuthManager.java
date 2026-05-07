package auth;

import org.apache.logging.log4j.Logger;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import reader.PropertyReader;
import utils.LoggerUtils;

public class AuthManager {

	private  static String accessToken;
	private static long expiryTime;
	
	private static Logger logger = LoggerUtils.getLogger(AuthManager.class);
	
	
	public static RequestSpecification setAuthType(RequestSpecification requestSpec, AuthType authType)
	{
		
		logger.info("Setting Authentication Type "+authType);
		
		switch (authType) 
		{
		case NO_AUTH: 
				 return requestSpec;
				
				
		case BASIC_AUTH:
				return requestSpec.auth().basic(PropertyReader.getProperty("ADMIN.USERNAME"), PropertyReader.getProperty("ADMIN.PASSWORD"));
				
		case DIGEST_AUTH:
				return requestSpec.auth().digest(PropertyReader.getProperty("DIGEST_ADMIN_USERNAME"), PropertyReader.getProperty("DIGEST_ADMIN_PASSWORD"));
				
		
		case BEARER_TOKEN:
				return requestSpec.header("Authorization","bearer "+PropertyReader.getProperty("BEARER_TOKEN"));
				
		case OAUTH2:
				String accessToken = generateAccessToken();
				return requestSpec.auth().preemptive().oauth2(accessToken);
				
		default:
				throw new RuntimeException("Enter Valid Authentication types");
		
		}	
	}
		
		
	private static String generateAccessToken()
	{
		logger.info("Checking Exisiting access token is expired or not?");
		
		if(accessToken != null && System.currentTimeMillis() < expiryTime)
		{
			logger.info("Using Existing Access token");
			
			return accessToken;
		}
			
		logger.info("Generating new access token");

		Response respnose =  RestAssured
		.given()
		.baseUri(PropertyReader.getProperty("AUTHENTICATION_SERVER_URL"))
		.formParam("grant_type", "password")
		.formParam("username", PropertyReader.getProperty("CLIENT_APP_USERNAME"))
		.formParam("password", PropertyReader.getProperty("CLIENT_APP_PASSWORD"))
		.formParam("client_id", PropertyReader.getProperty("CLIENT_ID"))
		.formParam("client_secret", PropertyReader.getProperty("CLIENT_SECRETE_ID"))
		.formParam("scope", PropertyReader.getProperty("scope"))
		.when()
		.post();
		
		accessToken = respnose.jsonPath().getString("token");
		long expiryTimeRemains  = respnose.jsonPath().getLong("expirtyTime");
	
		expiryTime = System.currentTimeMillis() + expiryTimeRemains;
		
		return accessToken;
		
	}
		

	
	
	
}
