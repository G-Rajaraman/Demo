package testData;

public class FlightData {
        String departure;
        String destination;
        String flightNumber;
        String airlineName;

        public FlightData(String departure, String destination, String flightNumber, String airlineName) {
            this.departure = departure;
            this.destination = destination;
            this.flightNumber = flightNumber;
            this.airlineName = airlineName;
        }

        @Override
        public String toString() {
            return departure + " -> " + destination + " | Flight: " + flightNumber + " | Airline: " + airlineName;
        }
    }
