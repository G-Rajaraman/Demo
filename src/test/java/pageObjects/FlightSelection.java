package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.ArrayList;
import java.util.List;

public class FlightSelection {
WebDriver driver;

public List<String> getAvailableFlights(){
    List<WebElement> flightList= driver.findElements(By.xpath("//tr/form[@name='VA43']"));
    List<String> flightNames=new ArrayList<>();
    for(WebElement flightListRow : flightList){
        String flightName=flightListRow.findElements(By.xpath(".//td[3]")).get(0).getText();
        flightNames.add(flightName);
    }
    return flightNames;
}

public FlightSelection(WebDriver driver)
{   this.driver=driver;
    PageFactory.initElements(driver,this);
}
}
