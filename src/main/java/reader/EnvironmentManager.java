package reader;

import org.apache.logging.log4j.Logger;

import utils.LoggerUtils;

public class EnvironmentManager {

	private static Logger logger = LoggerUtils.getLogger(EnvironmentManager.class);

	public static void readEnvironmentName() {
		logger.info("Reading Environment Name");

		String environmentName = System.getProperty("Env");

		if (environmentName == null) {
			environmentName = "qa";
		}

		logger.info("Executing Test Cases on " + environmentName.toUpperCase() + " Environment Name");

		PropertyReader.loadConfigFile(environmentName);

	}

	// mvn test
	// mvn test -Denv = qa

}
