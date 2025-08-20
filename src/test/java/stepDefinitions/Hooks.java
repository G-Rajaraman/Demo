package stepDefinitions;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import io.cucumber.java.Scenario;
import io.cucumber.java.*;
import utils.TextContextSetup;

import java.io.File;
import java.io.IOException;

public class Hooks {
	TextContextSetup tcs;
	WebDriver driver;
public Hooks(TextContextSetup tcs)
{
	this.tcs=tcs;
}
@Before
public void beforeHook()
{
	driver=tcs.tb.WebDriverManager();
	tcs.setdriver(driver);
}

@AfterStep
public void afterStep(Scenario scenario) throws IOException {
	if(scenario.isFailed())
	{
		File sourcePath=	((TakesScreenshot)tcs.tb.WebDriverManager()).getScreenshotAs(OutputType.FILE);
		byte [] fileContent= FileUtils.readFileToByteArray(sourcePath);
		scenario.attach(fileContent, "image/png", "image");
	}
}

@After
public void afterHook()
{
	driver.quit();
}
}
