package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.GenericUtils;

public class Homepage {

public WebDriver driver;
public void landingPageNav(String url) {
driver.get(url);
}
@FindBy(xpath = "(//select)[1]")
WebElement departureCityElement;
public void setDepartureCity(String departureCityValue)
{
GenericUtils.selectObj(departureCityElement).selectByValue(departureCityValue);
}
@FindBy(xpath = "(//select)[2]")
WebElement destinationCityElement;
public void setDestinationCity(String destinationCityValue)
{
GenericUtils.selectObj(destinationCityElement).selectByValue(destinationCityValue);
}
public void findFlightsBtn(String btnName)
{
	WebElement findFlightsBtnElement=driver.findElement(By.xpath("//input[@value='"+btnName+"']"));
	findFlightsBtnElement.click();
}

public Homepage(WebDriver driver)
{	this.driver=driver;
	PageFactory.initElements(driver,this);
}
}
