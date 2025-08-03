package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;

import io.cucumber.testng.CucumberOptions;

@CucumberOptions (
		 features = "src/test/resources/Feature Files", //Folder path of feature File
		 glue = {"stepDef", "hooks"},  //With Step Defination and Hooks =>Folder name of StepDefination classes anf Hooks Classes
		 plugin = { "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm" },
		 monochrome = true 
		)

//With TestNG 
public class TestRunner extends AbstractTestNGCucumberTests {
	
	

	

}
