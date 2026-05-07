package steps;

import org.apache.logging.log4j.Logger;

import io.cucumber.java.BeforeAll;
import reader.EnvironmentManager;
import utils.LoggerUtils;

public class Hooks {

	private static Logger logger = LoggerUtils.getLogger(Hooks.class);

	@BeforeAll
	public static void environmentSetup() {

		System.out.println("Executing Hooks...");

		logger.info("Setting Environment Name");

		EnvironmentManager.readEnvironmentName();
	}

}
