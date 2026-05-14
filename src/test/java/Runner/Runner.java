package Runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class) //bech n9oloulo rana bech ne5dmo b cucumber class
@CucumberOptions(  //bech ne5dmo ebl les option mta3 cucumber
		features="src\\test\\resources\\features", //chemin de features 
		glue="StepDef", // chemin mta3 win bech ysir el liaison mta3 el feature w scripet java
        plugin = {"pretty","html:target/cucumber-report.html"} // n9olou rani 7achti bech ta3meli rapport chemin win bech ykoun rapport mte3i
		)

public class Runner {

}
