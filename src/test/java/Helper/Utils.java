package Helper;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

public class Utils {
	
public static String getProperty(String property) throws Exception { //bech traja3li chaine de caractaire
		
		InputStream input = new FileInputStream("src\\test\\resources\\Properties\\Properties");
		
		Properties properties = new Properties();
		
		properties.load(input);
		
		return(properties.getProperty(property));
	}


}
