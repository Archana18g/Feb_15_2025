package config;

import java.io.InputStream;


import com.fasterxml.jackson.databind.ObjectMapper;

public class ConfigReader {
	
	public static RootConfig  config ;
	
	
	static {
		
		try {
			 ObjectMapper mapper = new ObjectMapper();
			 InputStream inputStream = ConfigReader.class.getClassLoader().getResourceAsStream("environment.json");
			 config = mapper.readValue(inputStream, RootConfig.class);
			 
		}
		catch(Exception e) {
			System.err.println("Failed to load the environment config");
			e.printStackTrace();
			
		}
	}
	
	public static EnvironmentConfig getActiveEnvironment() {
		
		String runtimeEnv = System.getProperty("env");
		String selectEnv ;
		String selectedEnv ;
		//Ternary Operator ?
		//(condition) ? data if true : data if false
		
		selectedEnv = (runtimeEnv != null ) ? runtimeEnv : config.getActiveEnv() ;
		
//		if(runtimeEnv != null)
//		{
//			selectEnv = runtimeEnv ;
//			
//		}
//		else {
//			
//			selectEnv = config.getActiveEnv();
//			
//			}
		System.out.println("Selected environment is : " + selectedEnv);
		
		 return config.getEnvironments().get(selectedEnv);
	}
	
}


	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	


