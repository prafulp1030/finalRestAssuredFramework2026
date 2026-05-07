package reader;

import java.io.FileInputStream;
import java.util.Properties;

import org.apache.logging.log4j.Logger;

import constant.ConfigPath;
import exceptions.ConfigurationsExceptions;
import utils.LoggerUtils;

public class PropertyReader {

	private static Logger logger = LoggerUtils.getLogger(PropertyReader.class);

	private static Properties prop;

	public static void loadConfigFile(String environmentName) {

		logger.info("loading and reading data from Properties file");

		prop = new Properties();

		String configPath = System.getProperty("user.dir") + "\\src\\test\\resources\\config\\env\\" + environmentName
				+ ".properties";

		try {
			FileInputStream fis = new FileInputStream(configPath);
			prop.load(fis);

		} catch (ConfigurationsExceptions e) {
			e.getLocalizedMessage();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public static String getProperty(String key) {
		logger.info("Reading test data from Property file " + key);
		return prop.getProperty(key);
	}

}
