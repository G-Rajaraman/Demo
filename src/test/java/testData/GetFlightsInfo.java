package testData;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GetFlightsInfo {
    static WebDriver driver;// = new ChromeDriver();
//   static ChromeOptions options=new ChromeOptions();

    List<String> departureCities = Arrays.asList("Paris", "Philadelphia", "Boston", "Portland", "San Diego", "Mexico City", "São Paolo");
    List<String> destinationCities = Arrays.asList("Buenos Aires", "Rome", "London", "Berlin", "New York", "Dublin", "Cairo");

    List<FlightData> allFlights = new ArrayList<>();

    public static void main(String[] args) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless"); // optional - remove to debug visually
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        new GetFlightsInfo().logicMethod();
        new GetFlightsInfo().printMethod();

        driver.quit();
    }


    public void logicMethod() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        for (String departure : departureCities) {
            for (String destination : destinationCities) {
                driver.get("https://blazedemo.com");

                wait.until(ExpectedConditions.presenceOfElementLocated(By.name("fromPort")));

                Select departureDropdown = new Select(driver.findElement(By.name("fromPort")));
                departureDropdown.selectByVisibleText(departure);

                Select destinationDropdown = new Select(driver.findElement(By.name("toPort")));
                destinationDropdown.selectByVisibleText(destination);

                driver.findElement(By.xpath("//input[@value='Find Flights']")).click();

                List<WebElement> flightRows = driver.findElements(By.xpath("//table//tr[position()>1]"));

                for (WebElement row : flightRows) {
                    String flightNumber = row.findElement(By.xpath("td[1]")).getText();
                    String airlineName = row.findElement(By.xpath("td[3]")).getText();

                    allFlights.add(new FlightData(departure, destination, flightNumber, airlineName));
                }
            }
        }
    }

    public void printMethod(){
        // You can now print or save the allFlights list in table format
        for (FlightData flight : allFlights) {
            System.out.println(flight);
        }
    }
}
