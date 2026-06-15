package utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class ConfigReader {
	public  static Properties properties;
	static {
		try {
			FileInputStream fs = new FileInputStream("src/main/resources/config.properties");
			try {
				properties = new Properties();
				properties.load(fs);
			} catch (Exception e) {
				
				e.printStackTrace();
			}
		} catch (FileNotFoundException e) {
			
			e.printStackTrace();
		}
	}
	public static String get(String key)   
	{
		return properties.getProperty(key);  
	}
	
	public static int getInt(String key)
	{
		return Integer.parseInt(get(key));
	}

}
