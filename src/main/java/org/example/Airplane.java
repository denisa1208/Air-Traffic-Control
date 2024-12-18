package org.example;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

enum FlightStatus {
    WAITING_FOR_TAKEOFF,
    DEPARTED,
    WAITING_FOR_LANDING,
    LANDED
}
public class Airplane {
    String model;
    String id;
    String starting_point;
    String destination;
    LocalTime departure_time_desired;
    LocalTime departure_time_concrete;
    FlightStatus flight_status;
    int emergency; // 1- urgenta, 0 - nu e urgenta


    // Constructor
    public Airplane(String model, String id, String starting_point, String destination, LocalTime departure_time_desired, LocalTime departure_time_concrete, FlightStatus flight_status, int emergency) {
        this.model = model;
        this.id = id;
        this.starting_point = starting_point;
        this.destination = destination;
        this.departure_time_desired = departure_time_desired;
        this.departure_time_concrete = departure_time_concrete;
        this.flight_status = flight_status;
        this.emergency = emergency;
    }

    // getters

    public String getModel() {
        return model;
    }

    public String getId() {
        return id;
    }

    public String getStarting_point() {
        return starting_point;
    }

    public String getDestination() {
        return destination;
    }

    public LocalTime getDeparture_time_desired() {
        return departure_time_desired;
    }

    public LocalTime getDeparture_time_concrete() {
        return departure_time_concrete;
    }

    public FlightStatus getFlight_status() {
        return flight_status;
    }

    public int getEmergency() {
        return emergency;
    }

    //setters
    public void setModel(String model) {
        this.model = model;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setStarting_point(String starting_point) {
        this.starting_point = starting_point;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void setDeparture_time_desired(LocalTime departure_time_desired) {
        this.departure_time_desired = departure_time_desired;
    }

    public void setDeparture_time_concrete(LocalTime departure_time_concrete) {
        this.departure_time_concrete = departure_time_concrete;
    }

    public void setFlight_status(FlightStatus flight_status) {
        this.flight_status = flight_status;
    }

    public void setEmergency(int emergency) {
        this.emergency = emergency;
    }


    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        if (this.departure_time_concrete != null) {
            return this.model + " - " + this.id + " - " + this.starting_point + " - " + this.destination + " - " + this.flight_status + " - " + this.departure_time_desired.format(formatter) + " - " + this.departure_time_concrete.format(formatter);
        }

        return this.model + " - " + this.id + " - " + this.starting_point + " - " + this.destination + " - " + this.flight_status + " - " + this.departure_time_desired.format(formatter);
    }
}

class WideBodyAirplane extends Airplane {

    public WideBodyAirplane(String model, String id, String starting_point, String destination, LocalTime departure_time_desired, LocalTime departure_time_concrete, FlightStatus flight_status, int emergency) {
        super(model, id, starting_point, destination, departure_time_desired, departure_time_concrete, flight_status, emergency);
    }

    @Override
    public String toString() {
        return "Wide Body - " + super.toString();
    }
}

class NarrowBodyAirplane extends Airplane {

    public NarrowBodyAirplane(String model, String id, String starting_point, String destination, LocalTime departure_time_desired, LocalTime departure_time_concrete, FlightStatus flight_status, int emergency) {
        super(model, id, starting_point, destination, departure_time_desired, departure_time_concrete, flight_status, emergency);
    }

    @Override
    public String toString() {
        return "Narrow Body - " + super.toString();
    }
}
