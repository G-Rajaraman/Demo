package stepDefinitions;

import io.cucumber.java.en.*;
import utils.TextContextSetup;

public class HomepageSteps {
	TextContextSetup tcs;
public HomepageSteps(TextContextSetup tcs){
	this.tcs=tcs;
}
@Given("I am on the Blazedemo homepage")
public void i_am_on_the_blazedemo_homepage() {
	tcs.pom.homepageObj().landingPageNav(tcs.qaUrl);
}
@When("I select {string} as the departure city")
public void i_select_as_the_departure_city(String departureCityName) {
	tcs.pom.homepageObj().setDepartureCity(departureCityName);
}
@When("I select {string} as the destination city")
public void i_select_as_the_destination_city(String destinationCityName) {
	tcs.pom.homepageObj().setDestinationCity(destinationCityName);
}
@When("I click on {string}")
public void i_click_on(String btnName) {
	if(btnName.equals("Find Flights")){
		tcs.pom.homepageObj().findFlightsBtn(btnName);
	}

   
}
}
