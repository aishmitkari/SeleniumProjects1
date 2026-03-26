package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "@failedScenarioFolder/failedScenario.txt",
		glue = "stepDefinations",
		dryRun = false,
		monochrome = true
	  )

public class FailedRunnerTest extends AbstractTestNGCucumberTests{

}
