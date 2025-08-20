package stepDefinitions;

import io.cucumber.java.en.*;
import org.testng.Assert;
import org.testng.util.Strings;
import utils.TextContextSetup;

import java.util.List;

public class FlightSelectionSteps {
TextContextSetup tcs;
public FlightSelectionSteps(TextContextSetup tcs){
	this.tcs=tcs;
}
@Then("I should see a list of available flights")
public void i_should_see_a_list_of_available_flights() {
	List<String> flightNames=tcs.pom.flightSelectionObj().getAvailableFlights();
	Assert.assertFalse(flightNames.isEmpty());

}
@When("I choose the first flight on the list")
public void i_choose_the_first_flight_on_the_list() {

}

}
