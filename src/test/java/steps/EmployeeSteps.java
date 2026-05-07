package steps;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.hamcrest.Matchers;
import org.yaml.snakeyaml.emitter.EmitterException;

import auth.AuthType;
import constant.SchemaPath;
import exceptions.EmployeeExceptions;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import service.EmployeeService;
import utils.JsonPath;
import validation.Assertion;

public class EmployeeSteps {
	Response response;

	@When("user create new employee without authentication")
	public void user_create_new_employee_without_authentication() {

		response = EmployeeService.postEmployeeService(AuthType.NO_AUTH);

	}

	@Then("user validate response first name should be string type")
	public void user_validate_response_first_name_should_be_string_type() {

		response.then().body("firstname", Matchers.instanceOf(String.class));

	}

	@Then("user validate response content type should be {string}")
	public void user_validate_response_content_type_should_be(String contenttype) {

		response.then().header("Content-Type", Matchers.containsString(contenttype));
	}

	@Then("user validate response json schema")
	public void user_validate_response_json_schema() throws FileNotFoundException {

		FileInputStream fis = new FileInputStream(
				System.getProperty("user.dir") + "//src/test/resources/schema/EmployeeSchema.json");

		response.then().body(JsonSchemaValidator.matchesJsonSchema(fis));

	}

	@When("user retrieve all employees without authentications")
	public void user_retrieve_all_employees_without_authentications() {

		response = EmployeeService.getAllEmployee(AuthType.NO_AUTH);

	}

	@Then("user validate status code should be {int}")
	public void user_validate_status_code_should_be(Integer statusCode) {

		Assertion.statusCode(response, statusCode);
	}

	@Then("user validate status line should be {string}")
	public void user_validate_status_line_should_be(String statusLine) {

		Assertion.statusLine(response, statusLine);
	}

	@Then("user validate response time should be below {int}")
	public void user_validate_response_time_should_be_below(Integer time) {

		Assertion.time(response, time);
	}

	@Then("user validate response content type headers")
	public void user_validate_response_content_type_headers() {

		Assertion.contentTypeHeader(response, "application/json");

	}

	@Then("user validate get all employee response 	schema")
	public void user_validate_get_all_employee_response_schema() {

		Assertion.validateSchema(response, SchemaPath.EMPOYEE_GET_ALL_SCHEMA);
	}

	@When("user retrieve all employees as per {string} and {string} value but without authentications")
	public void user_retrieve_all_employees_as_per_and_value_but_without_authentications(String querykeyName,
			String queryValye) {

		Map<String, Object> queryParam = new LinkedHashMap<String, Object>();
		queryParam.put(querykeyName, queryValye);

		response = EmployeeService.getAllEmployeeAsPerConditions(AuthType.NO_AUTH, queryParam);

	}

	@Then("user validate all employee city should be {string}")
	public void user_validate_all_employee_city_should_be(String cityName) {

		response.then().log().all();

		// find all pune city employee
//		response.then().assertThat().body("findAll{it.city == '"+cityName+"'}.city",
//				Matchers.everyItem(Matchers.equalTo(cityName)));

		Assertion.everyItem(response, "findAll{it.city == '" + cityName + "'}.city", cityName);

		List<String> listfirstname = response.jsonPath().getList("findAll{it.city == '" + cityName + "'}.firstname");

		System.out.println(listfirstname);
		System.out.println(listfirstname);
		System.out.println(listfirstname);
		System.out.println(listfirstname);

//
//		for (String value : listCity) {
//			Assert.assertEquals(value, "pune");
//		}

	}

	@Then("user validate {string} employee city should be {string}")
	public void user_validate_employee_city_should_be(String keyName, String value) {

		// response.then().body("find{it.firstname == 'Kajal'}.city",
		// Matchers.equalTo(value));

		// findAll or find() method works only with array
		// response.then().body("findAll{it == '" + keyName + "'}.city",
		// Matchers.everyItem(Matchers.equalTo(value)));

		Assertion.everyItem(response, "findAll{it.city == '" + keyName + "'}.city", value);
	}

	@When("user retrieve employees as per id but without authentications")
	public void user_retrieve_employees_as_per_id_but_without_authentications() {

		Map<String, Object> pathParam = new LinkedHashMap<String, Object>();
		pathParam.put("id", "22");

		response = EmployeeService.getEmployeeAsPerId(AuthType.NO_AUTH, pathParam);

	}

	@Then("user validate {string} last name should be {string}")
	public void user_validate_last_name_should_be(String keyName, String value) {

		if (JsonPath.getStringValue(response, "firstname") == keyName) {

			response.then().body("lastname", Matchers.equalTo(value));
		}

	}

	@Then("user validate get employee response schema")
	public void user_validate_get_employee_response_schema() {

		Assertion.validateSchema(response, SchemaPath.EMPOYEE_POST_PUT_GET_SCHEMA);

	}

}
