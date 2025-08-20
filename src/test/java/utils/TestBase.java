package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;

public class TestBase {
	public WebDriver driver;
	public Properties prop;
public TestBase() throws IOException {
	prop=new Properties();
	FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"\\src\\test\\resources\\Global.properties");
	prop.load(fis);
}
public WebDriver WebDriverManager() {
	if(driver==null) {
//		headless
//		ChromeOptions options =new ChromeOptions();
//		driver=new ChromeDriver(options.addArguments("--headless"));
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}

	return driver;
}
public String getUrl() {
	return prop.getProperty("qaUrl");
	
}
}
