package utils;

import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.Logger;

import io.restassured.response.Response;

public class JsonPath {

	private static Logger logger = LoggerUtils.getLogger(JsonPath.class);

	public static int getStatusCode(Response response) {
		logger.info("Capture status code " + response.getStatusCode());

		return response.statusCode();
	}

	public static String getStatusLine(Response response) {
		logger.info("Capture status Line " + response.getStatusLine());
		return response.statusLine();
	}

	public static Long getTime(Response response) {
		logger.info("Capture response latency or time " + response.time());
		return response.time();
	}

	public static int getIntegerValue(Response response, String key) {

		logger.info("Capture response payload integer value " + key + " :: " + response.jsonPath().getInt(key));

		return response.jsonPath().getInt(key);
	}

	public static long getLongValue(Response response, String key) {

		logger.info("Capture response payload Long value " + key + " :: " + response.jsonPath().getLong(key));

		return response.jsonPath().getLong(key);
	}

	public static String getStringValue(Response response, String key) {

		logger.info("Capture response payload String value " + key + " :: " + response.jsonPath().getString(key));

		return response.jsonPath().getString(key);
	}

	public static List getListValue(Response response, String key) {

		logger.info("Capture response payload List value " + key + " :: " + response.jsonPath().getList(key));
		return response.jsonPath().getList(key);
	}

	public static Map getMapValue(Response response, String key) {

		logger.info("Capture response payload Map value " + key + " :: " + response.jsonPath().getMap(key));

		return response.jsonPath().getMap(key);
	}

	// Convert Response payload into POJO DTO Classes :: Deserialization
	public static <T> T as(Response response, Class<T> t) {

		logger.info("Convert Response Payload into Response DTO Class " + t);

		return response.as(t);
	}

	public static String getHeader(Response response, String key) {
		logger.info("Capture response Headers value " + key + " :: " + response.header(key));

		return response.header(key);
	}

	public static <T> T find(Response response, String path, String condition, String expectedKeyName) {

		if (path == null) {
			String jsonFormatter = String.format("find{ %s }.%s", condition, expectedKeyName);
			return response.jsonPath().get(jsonFormatter);

		}

		if (path != null) {
			String jsonFormatter = String.format("%s.find{ %s }.%s", path, condition, expectedKeyName);
			return response.jsonPath().get(jsonFormatter);

		}

		return null;
	}

	public static <T> List<T> findAll(Response response, String path, String condition, String expectedKeyName) {

		if (path == null) {
			String jsonFormatter = String.format("findAll{ %s }.%s", condition, expectedKeyName);
			return response.jsonPath().get(jsonFormatter);

		}

		if (path != null) {
			String jsonFormatter = String.format("%s.findAll{ %s }.%s", path, condition, expectedKeyName);
			return response.jsonPath().get(jsonFormatter);

		}

		return null;

	}

	/*
	 * [ { id : 1, name : "a", }, { id : 2, name : "b", },
	 * 
	 * ]
	 * 
	 * 
	 */

}
