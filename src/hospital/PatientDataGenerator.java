package hospital;

import java.util.Random;
import java.io.PrintWriter;
import java.io.FileNotFoundException;

public class PatientDataGenerator {

    public static void main(String[] args) throws FileNotFoundException {

        Random random = new Random(2026);
        int arrivalMinute = 0;

        try (PrintWriter file = new PrintWriter("patients_demo.csv")) {

            file.println("ID,Name,Urgency,Arrival");

            for (int id = 1; id <= 100; id++) {

                String name = "Patient_" + id;
                int urgency = random.nextInt(5) + 1;

                arrivalMinute += random.nextInt(6);

                file.println(id + "," + name + ","
                        + urgency + "," + arrivalMinute);
            }
        }

        System.out.println("100 sample patient records generated.");
        System.out.println("File: patients_demo.csv");
    }
}