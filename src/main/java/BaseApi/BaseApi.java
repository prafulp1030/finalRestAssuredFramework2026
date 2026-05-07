package BaseApi;

import org.apache.logging.log4j.Logger;
import org.hamcrest.Matchers;

import auth.AuthManager;
import auth.AuthType;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import reader.PropertyReader;
import utils.LoggerUtils;

public class BaseApi {

	private static Logger logger = LoggerUtils.getLogger(BaseApi.class);
	
	
	public static RequestSpecification getRequestSpecification(AuthType authType)
	{
		
		logger.info("Get Request Specification Object using RequestSpec Builder class.");
		
		RequestSpecification requestSpec = 
	
				new RequestSpecBuilder()
		.setBaseUri(PropertyReader.getProperty("BASE_URL"))
		//.setBasePath(PropertyReader.getProperty("BASE_PATH_VERSION"))
		.addFilter(new RequestLoggingFilter())
		.addFilter(new ResponseLoggingFilter())
		.addHeader("Content-Type", "application/json")
		.setRelaxedHTTPSValidation()
		.build();
		
		logger.info("Configured Base URI, Request Log, Response Log and SSL Cerifications.");
		
		return AuthManager.setAuthType(requestSpec, authType);
	}
	
	
	public static ResponseSpecification getResponseSpecification(int statusCode, String statusLine, long time)
	{
		return new ResponseSpecBuilder()
		.expectStatusCode(Matchers.equalTo(statusCode))
		.expectStatusLine(Matchers.containsString(statusLine))
		.expectResponseTime(Matchers.lessThan(time))
		.build();
		
	}
	
	
}
