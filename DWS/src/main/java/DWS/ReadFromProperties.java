package DWS;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadFromProperties {
public static String readProperty(String key) throws IOException {
		
		Properties prop= new Properties();
		FileInputStream file = new FileInputStream(".\\src\\test\\resources\\DWSBase.properties");
		prop.load(file);
		
		String data = prop.getProperty(key);
		if(data == null) {
			throw new RuntimeException("key"+key+ "not found in properties.fies");
		}
		return data;
		
	} 
}
