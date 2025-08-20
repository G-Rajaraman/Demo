package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(features="classpath:features",glue = "stepDefinitions",dryRun=false,monochrome = false,
        plugin={"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "rerun:target/FailedScenarios.txt",
                "html:target/CucumberHtmlReport.html",
                "json:CucumberJsonReport.json"})
public class TestRunner extends AbstractTestNGCucumberTests{
    @Override
    @DataProvider(parallel = false)
public Object[][] scenarios()
{
    return super.scenarios();
}
}
