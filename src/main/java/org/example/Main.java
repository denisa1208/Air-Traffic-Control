package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.io.File;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;

import static org.example.Runway.flight_info;


public class Main {
    public static void main(String[] args) {
        if (args.length > 0) {
            System.out.println(args[0]);
            String arg = args[0];
            String inputFile = "src/main/resources/" + arg + "/input.in";
            Map<String, Runway<?>> runways = new HashMap<>();

            try (BufferedReader br = new BufferedReader(new FileReader(inputFile))) {
                String line;
                while ((line = br.readLine()) != null) {

                    String[] parts = line.split(" - ");
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
                    LocalTime timestamp = null;
                    try {
                        timestamp = LocalTime.parse(parts[0], formatter);
                    } catch (DateTimeParseException e) {
                        System.out.println("Eroare la parsarea timestamp-ului: " + parts[0]);
                        timestamp = LocalTime.of(0, 0, 0);
                    }
                    String command = (parts.length > 1) ? parts[1] : "";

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
                            runways.put(id, wideBodyAirplane);
                        } else if (airplaneAccepted.equals("narrow body")) {
                            Comparator<NarrowBodyAirplane> narrowBodyAirplaneComparator;
                            if (utility.equals("landing")) {
                                narrowBodyAirplaneComparator = Runway.landingEmergencyComparator();
                            } else {
                                narrowBodyAirplaneComparator = Runway.TakeoffComparator();
                            }
                            Runway<NarrowBodyAirplane> narrowBodyAirplane = new Runway<>(id, narrowBodyAirplaneComparator, utility);
                            runways.put(id, narrowBodyAirplane);
                        }

                    }

                    if (command.equals("allocate_plane")) {
                        Airplane airplane = null;
                        String id_plane = parts[2];
                        String model = parts[3];
                        String id = parts[4];
                        String starting_point = parts[5];
                        String destiantion = parts[6];
                        LocalTime departure_time_desired = LocalTime.parse(parts[7]);
                        String id_runway = parts[8];
                        if (destiantion.equals("Bucharest")) {
                            Runway<?> runway = runways.get(id_runway);
                            // doreste sa aterizeze
                            if (id_plane.equals("wide body")) {
                                airplane = new WideBodyAirplane(model, id, starting_point, destiantion, departure_time_desired, null, FlightStatus.WAITING_FOR_LANDING, 0);
                            } else {
                                airplane = new NarrowBodyAirplane(model, id, starting_point, destiantion, departure_time_desired, null, FlightStatus.WAITING_FOR_LANDING, 0);
                            }

                        } else {
                            // doreste sa decoleze
                            if (id_plane.equals("wide body")) {
                                airplane = new WideBodyAirplane(model, id, starting_point, destiantion, departure_time_desired, null, FlightStatus.WAITING_FOR_TAKEOFF, 0);
                            } else {
                                airplane = new NarrowBodyAirplane(model, id, starting_point, destiantion, departure_time_desired, null, FlightStatus.WAITING_FOR_TAKEOFF, 0);
                            }
                        }

                        if (parts.length > 9 && parts[9] != null) {
                            airplane.emergency = 1;
                            // System.out.println(emergency);
                        } else {
                            airplane.emergency = 0;
                        }

                        Runway<?> runway = runways.get(id_runway);
                        try {
                            runway.addAirplane(airplane, timestamp);

                           // runway.status = 1;
                        } catch (IncorrectRunwayException e) {
                            String outputFile = "src/main/resources/" + args[0] + "/board_exceptions.out";
                            File outFile = new File(outputFile);
                            outFile.getParentFile().mkdirs();

                            try(BufferedWriter bw = new BufferedWriter(new FileWriter(outFile, true))) {
                                bw.write(e.getMessage());
                                bw.newLine();

                            } catch (IOException exception) {
                                exception.getMessage();
                            }
                        }

                    } else if (command.equals("flight_info")) {
                        String airplane_id = parts[2];
                        flight_info(args[0], runways, airplane_id, timestamp);

                   } else if (command.equals("runway_info")) {

                        String id_runway = parts[2];
                        Runway<?> runway = runways.get(id_runway);
                        runway.Runway_Info(args[0], timestamp, id_runway, runways);

                    } else if (command.equals("permission_for_maneuver")) {
                        String id_runway = parts[2];
                        //System.out.println(timestamp);
                        Runway<?> runway = runways.get(id_runway);

                        try {
                            runway.Runway_permission(timestamp, id_runway, runways);
                        } catch (UnavailableRunwayException e) {
                            String outputFile = "src/main/resources/" + args[0] + "/board_exceptions.out";
                            File outFile = new File(outputFile);
                            outFile.getParentFile().mkdirs();

                            try(BufferedWriter bw = new BufferedWriter(new FileWriter(outFile, true))) {
                                bw.write(e.getMessage());
                                bw.newLine();

                            } catch (IOException exception) {
                                exception.getMessage();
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