package payload;

import org.apache.logging.log4j.Logger;

import constant.PayloadPath;
import pojo.Employee;
import reader.JsonReader;
import utils.LoggerUtils;

public class EmployeePayload {
	
	private static Logger logger = LoggerUtils.getLogger(EmployeePayload.class);

	public static String postPayload() {

		logger.info("Converting Request Payload Test data into Pojo classes");
		
		Employee employee = JsonReader.deserialization(PayloadPath.EMPLOYEE_POST_PAYLOAD, Employee.class);

		logger.info("Converting POJO Payload Test data into JSON of String");
		
		return JsonReader.serialization(employee);
	}

}
