package FileUtility;

import java.io.FileInputStream;
import java.util.Properties;
import java.io.IOException;

public class ReadFromProperty {

	public static String readProperty(String key) throws IOException {
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\configuration.properties");
		prop.load(fis);
		return prop.getProperty(key);
	}
}