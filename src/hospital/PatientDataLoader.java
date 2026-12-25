package hospital;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.ArrayList;

public class PatientDataLoader {

    public static ArrayList<PatientRecord> loadPatients(String fileName)
            throws FileNotFoundException {

        ArrayList<PatientRecord> patients = new ArrayList<>();

        try (Scanner scanner = new Scanner(new File(fileName))) {

            scanner.nextLine();

            while (scanner.hasNextLine()) {

                String[] parts = scanner.nextLine().split(",");

                PatientRecord patient = new PatientRecord(
                        Integer.parseInt(parts[0]),
                        parts[1],
                        Integer.parseInt(parts[2]),
                        Integer.parseInt(parts[3])
                );

                patients.add(patient);
            }
        }

        return patients;
    }

    public static void main(String[] args) throws FileNotFoundException {

        ArrayList<PatientRecord> patients =
                loadPatients("patients_demo.csv");

        System.out.println("Loaded patients: " + patients.size());
    }
}