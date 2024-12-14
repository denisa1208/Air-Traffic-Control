package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Runway<T extends Airplane> {
    List<T> airplanes;
    String id;
    Comparator<T> comparator;
    String utility;

    public Runway(String id, Comparator<T> comparator, String utility) {
        this.id = id;
        this.comparator = comparator;
        airplanes = new ArrayList<>();
        this.utility = utility; // landing sau takeoff
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUtility() {
        return utility;
    }

    public void setUtility(String utility) {
        this.utility = utility;
    }
    public List<T> getAirplanes() {
        return airplanes;
    }

    public void setAirplanes(List<T> airplanes) {
        this.airplanes = airplanes;
    }




    // prioritate crescatoare in functie de decolarea avionului
    public static <T extends Airplane> Comparator<T> TakeoffComparator() {
        return Comparator.comparing(T:: getDeparture_time_desired);
    }

    // prioritate in functie de urgenta la aterizare
    public static <T extends Airplane> Comparator<T> landingEmergencyComparator() {
       return Comparator.comparing(T::getEmergency, Comparator.reverseOrder()).thenComparing(T::getDeparture_time_desired);
    }

    public void addAirplane(Airplane airplane) {
        airplanes.add((T) airplane);
        airplanes.sort(comparator);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(id);
        sb.append("\n");
        for (T airplane : airplanes) {
            sb.append(airplane.toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}
