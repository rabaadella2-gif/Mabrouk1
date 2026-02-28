package Helper;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

public class Utils {
	
public static String getProprty(String Property) throws Exception {
		
		InputStream input = new FileInputStream ("src\\test\\resources\\Properties\\properties");
		
		Properties properties = new Properties();
		properties.load(input);
		return (properties.getProperty (Property));
	
		
	}

}
