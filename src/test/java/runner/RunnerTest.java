package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.CucumberOptions.SnippetType;

@CucumberOptions(
		features = "src/test/resources/features",
		glue = "steps",
		dryRun = false,
		tags = "@Test",
		monochrome = true,
		snippets =  SnippetType.UNDERSCORE,
		plugin =  
		{		"pretty",
				"rerun:FailedScreenshot/failedScreenshot.txt",
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
		}
		
		)
public class RunnerTest extends AbstractTestNGCucumberTests{

}

