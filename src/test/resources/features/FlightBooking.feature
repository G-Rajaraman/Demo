Feature: Booking a flight on Blazedemo
Scenario: Successful flight search and purchase
Given I am on the Blazedemo homepage
When I select "Paris" as the departure city
And I select "Buenos Aires" as the destination city
And I click on "Find Flights"
Then I should see a list of available flights
When I choose the first flight on the list
And I enter valid purchase details
And I click on "Purchase Flight"
Then I should see a purchase confirmation page