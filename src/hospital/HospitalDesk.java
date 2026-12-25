package hospital;

import edu.princeton.cs.algs4.MinPQ;
import edu.princeton.cs.algs4.MaxPQ;
import edu.princeton.cs.algs4.Queue;
import edu.princeton.cs.algs4.SeparateChainingHashST;
import edu.princeton.cs.algs4.Insertion;
import java.util.Comparator;

public class HospitalDesk {

    private MinPQ<PatientRecord> waitingPatients =
            new MinPQ<>(new TriageOrder());

    private SeparateChainingHashST<Integer, PatientRecord> patientIndex =
            new SeparateChainingHashST<>();

    private Queue<PatientRecord> treatedPatients = new Queue<>();

    private int nextPatientId = 1;
    private int currentMinute = 0;

    private static final int TREATMENT_DURATION = 10;

    public PatientRecord findPatient(int id) {
        return patientIndex.get(id);
    }

    public PatientRecord registerPatient(String fullName, int urgencyLevel) {

        if (fullName == null || fullName.trim().isEmpty()) {
            return null;
        }

        if (urgencyLevel < 1 || urgencyLevel > 5) {
            return null;
        }

        PatientRecord patient = new PatientRecord(
                nextPatientId++,
                fullName.trim(),
                urgencyLevel,
                currentMinute
        );

        //adds the patient to the index and waiting queue
        patientIndex.put(patient.getPatientId(), patient);
        waitingPatients.insert(patient);

        return patient;
    }

    //processes the next patient according to priority
    public PatientRecord treatNextPatient() {

        if (waitingPatients.isEmpty()) {
            return null;
        }

        PatientRecord patient = waitingPatients.delMin();

        patient.markTreated(currentMinute);
        treatedPatients.enqueue(patient);

        currentMinute += TREATMENT_DURATION;

        return patient;
    }

    //displays waiting patients without removing them
    public void listWaitingPatients() {

        if (waitingPatients.isEmpty()) {
            System.out.println("No patients waiting.");
            return;
        }

        for (PatientRecord patient : waitingPatients) {

            System.out.println("ID: " + patient.getPatientId()
                    + " | Name: " + patient.getFullName()
                    + " | Urgency: " + patient.getUrgencyLevel()
                    + " | Arrival: " + patient.getArrivalMinute());
        }
    }

    //displays a patient using the registration id
    public void displayPatient(int id) {

        PatientRecord patient = findPatient(id);

        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }

        System.out.println("ID: " + patient.getPatientId());
        System.out.println("Name: " + patient.getFullName());
        System.out.println("Urgency: " + patient.getUrgencyLevel());
        System.out.println("Arrival: " + patient.getArrivalMinute());
        System.out.println("Treated: " + (patient.isTreated() ? "Yes" : "No"));

        if (patient.isTreated()) {
            System.out.println("Waiting time: " + patient.getWaitingMinutes());
        }
    }

    //displays previously treated patients
    public void listTreatedPatients() {

        if (treatedPatients.isEmpty()) {
            System.out.println("No treated patients.");
            return;
        }

        for (PatientRecord patient : treatedPatients) {

            System.out.println("ID: " + patient.getPatientId()
                    + " | Name: " + patient.getFullName()
                    + " | Wait: " + patient.getWaitingMinutes());
        }
    }

    //displays waiting time statistics by urgency level
    public void displayStatistics() {

        int[] counts = new int[6];
        long[] totalWaits = new long[6];
        int[] longestWaits = new int[6];

        for (PatientRecord patient : treatedPatients) {

            int level = patient.getUrgencyLevel();
            int wait = patient.getWaitingMinutes();

            counts[level]++;
            totalWaits[level] += wait;

            if (wait > longestWaits[level]) {
                longestWaits[level] = wait;
            }
        }

        System.out.println("===== HOSPITAL STATISTICS =====");
        System.out.println("Total registered: " + patientIndex.size());
        System.out.println("Waiting patients: " + waitingPatients.size());
        System.out.println("Treated patients: " + treatedPatients.size());

        for (int level = 1; level <= 5; level++) {

            if (counts[level] > 0) {

                double average = (double) totalWaits[level] / counts[level];

                System.out.println("Urgency " + level
                        + " | Average wait: " + average
                        + " | Maximum wait: " + longestWaits[level]);
            }
        }
    }

    //shows the three patients with the longest waiting times
    public void displayLongestWaits() {

        MaxPQ<PatientRecord> longestWaits = new MaxPQ<>(
                (first, second) -> Integer.compare(
                        first.getWaitingMinutes(),
                        second.getWaitingMinutes())
        );

        for (PatientRecord patient : treatedPatients) {
            longestWaits.insert(patient);
        }

        System.out.println("\n--- LONGEST WAITING TIMES ---");

        if (longestWaits.isEmpty()) {
            System.out.println("No treated patients.");
            return;
        }

        for (int rank = 1; rank <= 3 && !longestWaits.isEmpty(); rank++) {
            PatientRecord patient = longestWaits.delMax();

            System.out.println(rank + ". " + patient.getFullName()
                    + " | Wait: " + patient.getWaitingMinutes()
                    + " minutes");
        }
    }

    //sorts treated patients by their waiting times
    public void displaySortedWaits() {

        PatientRecord[] sortedPatients =
                new PatientRecord[treatedPatients.size()];

        int index = 0;

        for (PatientRecord patient : treatedPatients) {
            sortedPatients[index++] = patient;
        }

        Comparator<PatientRecord> waitOrder =
                (first, second) -> Integer.compare(
                        first.getWaitingMinutes(),
                        second.getWaitingMinutes());

        Insertion.sort(sortedPatients, waitOrder);

        System.out.println("\n--- SORTED WAITING TIMES ---");

        for (PatientRecord patient : sortedPatients) {
            System.out.println(patient.getFullName()
                    + " | Wait: " + patient.getWaitingMinutes()
                    + " minutes");
        }
    }

}