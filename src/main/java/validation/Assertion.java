package validation;

import java.io.FileInputStream;
import java.util.List;

import org.hamcrest.Matchers;

import exceptions.ApiExceptions;
import exceptions.ConfigurationsExceptions;
import exceptions.FrameworkExceptions;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;

public class Assertion {

	/*
	 * Verify status code, status Line, Response time, response headers, and
	 * Response Payload.
	 * 
	 */

	public static void statusCode(Response response, int expectedStatuscode) {

		try {
			if (response.statusCode() != expectedStatuscode) {
				throw new ApiExceptions("API Faild failed to Expected Status Code is not Matched");
			}

		} catch (FrameworkExceptions e) {
			e.getLocalizedMessage();
		}

		response.then().assertThat().statusCode(Matchers.equalTo(expectedStatuscode));

	}

	public static void statusLine(Response response, String statusLine) {

		try {
			if (!response.statusLine().contains(statusLine)) {
				throw new ApiExceptions("API Failed due to Mismatch in Status Line");
			}

		} catch (FrameworkExceptions e) {
			e.getLocalizedMessage();
		}

		response.then().assertThat().statusLine(Matchers.containsString(statusLine));
	}

	public static void time(Response response, int time) {
		response.then().assertThat().time(Matchers.lessThan((long) time));
	}

	public static void contentTypeHeader(Response response, String contentTypeValue) {
		response.then().assertThat().header("Content-Type", Matchers.containsString(contentTypeValue));
	}

	public static void headers(Response response, String headerKeyName, String headerValue) {
		response.then().assertThat().header(headerValue, Matchers.containsString(headerValue));
	}

	public static void equalTo(Response response, String path, String value) {
		response.then().assertThat().body(path, Matchers.equalTo(value));
	}

	public static void containsString(Response response, String path, String value) {
		response.then().assertThat().body(path, Matchers.containsString(value));
	}

	public static void notNullValue(Response response, String path) {

		try {
			if (response.body().jsonPath().get(path) == null) {
				throw new ApiExceptions("API Response Payload path is not found");
			}
		} catch (FrameworkExceptions e) {
			e.getLocalizedMessage();
		}

		response.then().assertThat().body(path, Matchers.notNullValue());

	}

	public static void valueTypeShouldBeString(Response response, String key) {

		try {
			if (response.body().jsonPath().get(key) == null) {
				throw new ApiExceptions("API Response Payload path is not found");
			}
		} catch (FrameworkExceptions e) {
			e.getLocalizedMessage();
		}

		response.then().assertThat().body(key, Matchers.instanceOf(String.class));
	}

	public static void valueTypeShouldBeInteger(Response response, String key) {

		try {
			if (response.body().jsonPath().get(key) == null) {
				throw new ApiExceptions("API Response Payload path is not found");
			}
		} catch (FrameworkExceptions e) {
			e.getLocalizedMessage();
		}

		response.then().assertThat().body(key, Matchers.instanceOf(Integer.class));
	}

	public static void valueTypeShouldBeLong(Response response, String key) {

		try {
			if (response.jsonPath().get(key) == null) {
				throw new ApiExceptions("API Response payload key value is not found");
			}
		} catch (FrameworkExceptions e) {
			e.getLocalizedMessage();
		}

		response.then().assertThat().body(key, Matchers.instanceOf(Long.class));
	}

	public static void valueTypeShouldBeBoolean(Response response, String key) {
		response.then().assertThat().body(key, Matchers.instanceOf(Boolean.class));
	}

	public static void valueTypeShouldBeArrayss(Response response, String key) {
		response.then().assertThat().body(key, Matchers.instanceOf(List.class));
	}

	public static void valueShouldBeLessThanOrEqualTo(Response response, String key, int value) {

		try {
			if (response.jsonPath().get(key) == null) {
				throw new ApiExceptions("API Response payload key value is not found");
			}
		} catch (FrameworkExceptions e) {
			e.getLocalizedMessage();
		}

		response.then().assertThat().body(key, Matchers.lessThanOrEqualTo(value));

	}

	public static void valueShouldBeGreaterThanOrEqualTo(Response response, String key, int value) {

		try {
			if (response.jsonPath().get(key) == null) {
				throw new ApiExceptions("API Response payload key value is not found");
			}
		} catch (FrameworkExceptions e) {
			e.getLocalizedMessage();
		}

		response.then().assertThat().body(key, Matchers.greaterThanOrEqualTo(value));
	}

	public static void item(Response response, String key, String item) {
		response.then().assertThat().body(key, Matchers.hasItem(item));
	}

	public static void items(Response response, String key, List<String> items) {

		try {
			if (response.jsonPath().get(key) == null) {
				throw new ApiExceptions("API Response payload key value is not found");
			}
		} catch (FrameworkExceptions e) {
			e.getLocalizedMessage();
		}

		response.then().assertThat().body(key, Matchers.hasItem(items));
	}

	public static void everyItem(Response response, String key, String items) {

		try {
			if (response.jsonPath().get(key) == null) {
				throw new ApiExceptions("API Response payload key value is not found");
			}
		} catch (FrameworkExceptions e) {
			e.getLocalizedMessage();
		}

		response.then().assertThat().body(key, Matchers.everyItem(Matchers.equalTo(items)));
	}

	public static void validateSchema(Response response, String JsonFileName) {

		try {
			FileInputStream fis = new FileInputStream(JsonFileName);
			response.then().assertThat().body(JsonSchemaValidator.matchesJsonSchema(fis));

		} catch (ConfigurationsExceptions e) {
			e.getLocalizedMessage();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
