package reader;

import java.io.FileInputStream;

import org.apache.logging.log4j.Logger;

import com.fasterxml.jackson.databind.ObjectMapper;

import exceptions.JsonReaderExceptions;
import utils.LoggerUtils;

public class JsonReader {

	private static Logger logger = LoggerUtils.getLogger(JsonReader.class);

	private static ObjectMapper mapper;

	static {
		logger.info("Creating Object of ObjectMapper class to achieve serialiation and deserialization concept");

		mapper = new ObjectMapper();
	}

	public static String serialization(Object objectName) {

		try {
			logger.info("Achiching deserilization concept.");
			return mapper.writeValueAsString(objectName);

		} catch (JsonReaderExceptions e) {
			e.getLocalizedMessage();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public static <T> T deserialization(String payloadFilePath, Class<T> t) {

		try {
			logger.info("Achiching serialization concept");
			FileInputStream fis = new FileInputStream(payloadFilePath);

			return mapper.readValue(fis, t);

		} 
		catch(JsonReaderExceptions e)
		{
			e.getLocalizedMessage();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

}
