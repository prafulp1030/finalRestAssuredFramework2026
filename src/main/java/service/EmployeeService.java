package service;

import java.util.Map;

import org.apache.logging.log4j.Logger;

import auth.AuthType;
import client.BaseClient;
import endpoints.EmployeeEndpoint;
import exceptions.EmployeeExceptions;
import io.restassured.response.Response;
import payload.EmployeePayload;
import utils.LoggerUtils;

public class EmployeeService {

	private static Logger logger = LoggerUtils.getLogger(EmployeeService.class);

	public static Response postEmployeeService(AuthType authType) {

		logger.info("creating new Employee using POST Request");

		Response response = BaseClient.post(authType, EmployeePayload.postPayload(), EmployeeEndpoint.CREATE_EMPLOYEE,
				201, "Created", 5000);

		if (response == null) {
			throw new EmployeeExceptions("Invalid Employee Response from Server");
		}

		return response;

	}

	public static Response getAllEmployee(AuthType authType) {
		logger.info("get all employee using GET Request");
		Response response = BaseClient.get(authType, EmployeeEndpoint.GET_ALL_EMPLOYEE);

		if (response == null) {
			throw new EmployeeExceptions("Invalid Employee Response from Server");
		}

		return response;

	}

	public static Response getAllEmployeeAsPerConditions(AuthType authType, Map<String, Object> queryParam) {
		logger.info("Get all Employee using GET Request with Query Parameter " + queryParam);

		return BaseClient.get(authType, null, queryParam, EmployeeEndpoint.GET_ALL_EMPLOYEE);
	}

	public static Response getEmployeeAsPerId(AuthType authType, Map<String, Object> pathParam) {
		logger.info("Get Employee using path Parameter " + pathParam);
		return BaseClient.get(authType, pathParam, null, EmployeeEndpoint.GET_EMPLOYEE_AS_PER_ID);
	}

}
