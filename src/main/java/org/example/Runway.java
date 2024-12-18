package org.example;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.SQLOutput;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.lang.Exception;
import java.lang.Throwable;


public class Runway<T extends Airplane > {
    List<T> airplanes;
    final String id;
    Comparator<T> comparator;
    String utility;
    int status; // 1 - occupied, 0 - free
    LocalTime permission_time;

    public Runway(String id, Comparator<T> comparator, String utility) {
        this.id = id;
        this.comparator = comparator;
        airplanes = new ArrayList<>();
        this.utility = utility; // landing sau takeoff
    }

    public String getId() {
        return id;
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
        return Comparator.<T, Integer>comparing(airplane -> airplane.getEmergency() == 1 ? 0 : 1)
                .thenComparing(T::getDeparture_time_desired);
    }

    public void addAirplane(Airplane airplane, LocalTime timestamp) throws IncorrectRunwayException {
        if ((utility.equals("takeoff") && airplane.flight_status == FlightStatus.WAITING_FOR_LANDING) || (utility.equals("landing") && airplane.flight_status == FlightStatus.WAITING_FOR_TAKEOFF)) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
            throw new IncorrectRunwayException(timestamp, timestamp.format(formatter) + " | The chosen runway for allocating the plane is incorrect");
        }
        System.out.println("caz");
        airplanes.add((T) airplane);
        airplanes.sort(comparator);
    }

    public void addAirplaneEmergency(Airplane airplane, LocalTime timestamp) {
        int i = 0;
        while(airplanes.get(i).emergency == 1) {
            i++;
        }
        if (i == 0) {
            airplanes.add(0, (T) airplane);
        } else {
            airplanes.add(i, (T) airplane);
        }

        System.out.println("caz em" + airplane.toString());
//        airplanes.sort((airplane1, airplane2) -> {
//            if (airplane1.getEmergency() == 1 && airplane2.getEmergency() == 1) {
//                return airplane1.getDeparture_time_desired().compareTo(airplane2.getDeparture_time_desired());
//            }
//            return 0;
//        });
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

    public static void flight_info(String filename, Map<String, Runway<?>> runways, String airplane_id, LocalTime timestamp) {
        String outputFilePath = "src/main/resources/" + filename + "/flight_info.out";

        File outputFile = new File(outputFilePath);
        outputFile.getParentFile().mkdirs();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile, true))) {
            for (Runway<?> runway : runways.values()) {
                for (Airplane airplane : runway.getAirplanes()) {
                    if (airplane.getId().equals(airplane_id)) {

                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
                        String outputLine = timestamp.format(formatter) + " | " + airplane.toString();

                        writer.write(outputLine);
                        writer.newLine();
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Eroare la scrierea in fisierul " + outputFilePath + ": " + e.getMessage());
        }
    }

    public void Runway_Info(String filename, LocalTime timestamp, String id_runway, Map<String, Runway<?>> runways) {
        Runway<?> runway = runways.get(id_runway);
        int ok = 1; // runway is free
        String status_runway = "FREE";
        //System.out.println(id_runway + " " + timestamp + " -" + runway.permission_time);
        if (runway.permission_time != null && (timestamp.isBefore(runway.permission_time) || timestamp.equals(runway.permission_time))) {
           status_runway = "OCCUPIED";

        }
//        String status_runway = "";
//        if (runway.status == 0) {
//            status_runway = "FREE";
//        } else if (runway.status == 1) {
//            status_runway = "OCCUPIED";
//        }

//        for (Airplane airplane : runway.getAirplanes()) {
//            if (airplane.flight_status == FlightStatus.DEPARTED || airplane.flight_status == FlightStatus.LANDED) {
//                ok = 0;
//                status_runway = "OCCUPIED";
//                break;
//            }
//        }


        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH-mm-ss");
        String date = timestamp.format(formatter);
        String outputFile = "src/main/resources/" + filename + "/runway_info_" + id_runway + "_" + date + ".out";
        File outFile = new File(outputFile);
        outFile.getParentFile().mkdirs();

        try(BufferedWriter bw = new BufferedWriter(new FileWriter(outFile, true))) {
            bw.write(id_runway + " - "+ status_runway);
            bw.newLine();
            for (Airplane airplane : runway.getAirplanes()) {
                if (airplane.flight_status == FlightStatus.WAITING_FOR_LANDING || airplane.flight_status == FlightStatus.WAITING_FOR_TAKEOFF) {
                    bw.write(airplane.toString());
                    bw.newLine();
                }

            }

        } catch (IOException exception) {
            exception.getMessage();
        }

    }

    public void Runway_permission(LocalTime timestamp, String id_runway, Map<String, Runway<?>> runways) throws UnavailableRunwayException {
        Runway<?> runway = runways.get(id_runway);
        if (runway.permission_time == null || runway.permission_time.isBefore(timestamp)) {
            if (runway.utility.equals("landing")) {
                // aterizare
                runway.permission_time = timestamp.plusMinutes(10);
                //System.out.println(runway.permission_time + " " +  timestamp.format(DateTimeFormatter.ofPattern("HH:mm:ss")));
                Airplane airplane = null;
                int i = 0;
                // mai intai luam avionul care are urgent de pana acum
                while(runway.airplanes.get(i).flight_status == FlightStatus.LANDED && i < airplanes.size()) {
                    i++;
                }
                airplane = runway.airplanes.get(i);

                airplane.flight_status = FlightStatus.LANDED;
                airplane.setDeparture_time_concrete(timestamp);
                //System.out.println(airplane.toString());
            } else {
                // decolare
                //System.out.println(runway.permission_time + "timp");

                runway.permission_time = timestamp.plusMinutes(5);
                Airplane airplane = null;
                int i = 0;
                while(runway.airplanes.get(i).flight_status == FlightStatus.DEPARTED && i < airplanes.size()) {
                    i++;
                }
                airplane = runway.airplanes.get(i);

                airplane.flight_status = FlightStatus.DEPARTED;
                airplane.setDeparture_time_concrete(timestamp);
                //System.out.println(airplane.toString());
            }
            runway.status = 0;
        } else {
            runway.status = 1;
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
            throw new UnavailableRunwayException(timestamp, timestamp.format(formatter) + " | The chosen runway for maneuver is currently occupied");
        }


    }
}
