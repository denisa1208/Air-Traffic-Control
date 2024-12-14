package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        if (args.length > 0) {
            System.out.println(args[0]);
            String arg = args[0];
            String inputFile = "src/main/resources/" + arg + "/input.in";
            List<Runway<?>> runways = new ArrayList<>();

            try (BufferedReader br = new BufferedReader(new FileReader(inputFile))) {
                String line;
                while ((line = br.readLine()) != null) {

                    String[] parts = line.split(" - ");
                    LocalTime timestamp = LocalTime.parse(parts[0]);
                    String command = parts[1];

                    if (command.equals("add_runway_in_use")) {
                        String id = parts[2];
                        String utility = parts[3];
                        String airplaneAccepted = parts[4];
                        if (airplaneAccepted.equals("wide body")) {
                            Comparator<WideBodyAirplane> wideBodyAirplaneComparator;
                            if (utility.equals("landing")) {
                                wideBodyAirplaneComparator = Runway.landingEmergencyComparator();
                            } else {
                                wideBodyAirplaneComparator = Runway.TakeoffComparator();
                            }
                            Runway<WideBodyAirplane> wideBodyAirplane = new Runway<>(id, wideBodyAirplaneComparator, utility);
                            runways.add(wideBodyAirplane);
                        } else if (airplaneAccepted.equals("narrow body")) {
                            Comparator<NarrowBodyAirplane> narrowBodyAirplaneComparator;
                            if (utility.equals("landing")) {
                                narrowBodyAirplaneComparator = Runway.landingEmergencyComparator();
                            } else {
                                narrowBodyAirplaneComparator = Runway.TakeoffComparator();
                            }
                            Runway<NarrowBodyAirplane> narrowBodyAirplane = new Runway<>(id, narrowBodyAirplaneComparator, utility);
                            runways.add(narrowBodyAirplane);
                        }
                    }

                    if (command.equals("allocate_plane")) {
                        String id_plane = parts[2];
                        String model = parts[3];
                        String id = parts[4];
                        String starting_point = parts[5];
                        String destiantion = parts[6];
                        LocalTime departure_time_desired = LocalTime.parse(parts[7]);
                        String id_runway = parts[8];
                        if (destiantion.equals("Bucharest")) {
                            // doreste sa aterizeze
                            Airplane airplane = new Airplane(model, id, starting_point, destiantion, departure_time_desired, null, FlightStatus.WAITING_FOR_LANDING, 0);
                            for (Runway<?> runway : runways) {
                                if (runway.getId().equals(id_runway)) {
                                    runway.addAirplane(airplane);
                                }
                            }

                        } else {
                            // doreste sa decoleze
                            Airplane airplane = new Airplane(model, id, starting_point, destiantion, departure_time_desired, null, FlightStatus.WAITING_FOR_TAKEOFF, 0);
                            for (Runway<?> runway : runways) {
                                if (runway.getId().equals(id_runway)) {
                                    runway.addAirplane(airplane);
                                }
                            }
                        }

                    } else if (command.equals("flight_info")) {
                        String airplane_id = parts[2];
                        for (Runway<?> runway : runways) {
                            for (Airplane airplane : runway.getAirplanes()) {
                                if (airplane.getId().equals(airplane_id)) {
                                    System.out.println(airplane.toString());
                                }
                            }
                        }

                    }

                }



            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("Tema2");
        }
    }
}