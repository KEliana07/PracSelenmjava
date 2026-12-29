package Parabank.runnerfile;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions (
		//Aqui solo se ejecuta el archivo ParabankLogin.featur
		//features="src/test/java/cucumberFramework/featurefiles/ParabankLogin.feature",
		
		features = "src/test/java/com/vinothqa/bankingfeaturefiles",
		glue= "Parabank.stepdefinition",
		stepNotifications = true,
		dryRun = false,
		plugin = {"pretty","html:target/cucumberreport.html",
				"json:target/cucumberjson.json",
				"junit:target/cucumberxml.xml"}
		
		//Debajo se menciona las @Regression, @Smoke or @Sanity, not @Regression
			//	tags = "not @Regression"
				
				)
public class RunnerClass {
	
    
}