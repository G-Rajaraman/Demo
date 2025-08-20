package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import utils.GenericUtils;
import utils.TextContextSetup;

public class PageObjectManager {
	WebDriver driver;
	TextContextSetup tcs;

public Homepage homepageObj() {
	return new Homepage(driver);
}
public FlightSelection flightSelectionObj() {
	return new FlightSelection(driver);
}

//public GenericUtils genericUtilsObj() {
//		return new GenericUtils();
//	}

public PageObjectManager(WebDriver driver) {
		this.driver=driver;
}

}
