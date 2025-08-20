package utils;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import pageObjects.PageObjectManager;

public class TextContextSetup {
	public WebDriver driver;
	public PageObjectManager pom;
	public TestBase tb;
	public String qaUrl;

public TextContextSetup() throws IOException {
	tb=new TestBase();
}

public void setdriver(WebDriver driver)
{
	this.driver=driver;
	pom=new PageObjectManager(driver);
	qaUrl=tb.getUrl();
}
}
