package hospital;

import edu.princeton.cs.algs4.SeparateChainingHashST;

public class RecordPractice {

    public static void main(String[] args) {

        SeparateChainingHashST<Integer, PatientRecord> patientIndex
                = new SeparateChainingHashST<>();

        patientIndex.put(1, new PatientRecord(1, "Emma", 4, 10));
        patientIndex.put(2, new PatientRecord(2, "Sarah", 1, 15));
        patientIndex.put(3, new PatientRecord(3, "Anna", 3, 20));

        //finds a patient by registration id
        PatientRecord found = patientIndex.get(2);

        if (found != null) {
            System.out.println("Patient found: " + found.getFullName());
        }

        System.out.println("Total records: " + patientIndex.size());

        if (!patientIndex.contains(99)) {
            System.out.println("Patient not found.");
        }
    }
}