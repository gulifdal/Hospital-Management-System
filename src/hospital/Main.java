package hospital;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        HospitalDesk desk = new HospitalDesk();

        boolean running = true;

        while (running) {

            System.out.println();
            System.out.println("===== HOSPITAL MANAGEMENT =====");
            System.out.println("1. Register patient");
            System.out.println("2. Treat next patient");
            System.out.println("3. View waiting patients");
            System.out.println("4. Find patient");
            System.out.println("5. View treatment history");
            System.out.println("6. View statistics");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":

                    System.out.print("Enter patient name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter urgency level (1-5): ");

                    try {
                        int urgency = Integer.parseInt(scanner.nextLine());

                        PatientRecord registered =
                                desk.registerPatient(name, urgency);

                        if (registered == null) {
                            System.out.println("Invalid patient information.");
                        } else {
                            System.out.println("Patient registered successfully.");
                            System.out.println("Patient ID: " + registered.getPatientId());
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid number.");
                    }

                    break;

                case "2":

                    PatientRecord treated = desk.treatNextPatient();

                    if (treated == null) {
                        System.out.println("No patients waiting.");
                    } else {
                        System.out.println("Patient treated: " + treated.getFullName());
                        System.out.println("Waiting time: " + treated.getWaitingMinutes()
                                + " minutes");
                    }

                    break;

                case "3":
                    desk.listWaitingPatients();
                    break;

                case "4":

                    System.out.print("Enter patient ID: ");

                    try {
                        int id = Integer.parseInt(scanner.nextLine());
                        desk.displayPatient(id);

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid patient ID.");
                    }

                    break;

                case "5":
                    desk.listTreatedPatients();
                    break;

                case "6":
                    desk.displayStatistics();
                    desk.displayLongestWaits();
                    desk.displaySortedWaits();
                    break;

                case "0":
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Option not available.");
            }
        }

        scanner.close();
    }
}