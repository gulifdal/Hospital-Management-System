package hospital;

import edu.princeton.cs.algs4.Queue;
import edu.princeton.cs.algs4.MinPQ;

import java.io.FileNotFoundException;

public class PriorityShiftPractice {

    public static void main(String[] args) throws FileNotFoundException {

        Queue<PatientRecord> arrivals = new Queue<>();
        MinPQ<PatientRecord> waitingLine = new MinPQ<>(new TriageOrder());

        for (PatientRecord patient :
                PatientDataLoader.loadPatients("patients_demo.csv")) {

            arrivals.enqueue(patient);
        }

        int currentMinute = 0;
        int treatmentDuration = 10;
        int[] patientCounts = new int[6];
        long[] totalWaiting = new long[6];
        int[] longestWaiting = new int[6];

        while (!arrivals.isEmpty() || !waitingLine.isEmpty()) {

            //advances the clock when nobody is waiting
            if (waitingLine.isEmpty() && !arrivals.isEmpty()) {
                currentMinute = Math.max(currentMinute,
                        arrivals.peek().getArrivalMinute());
            }

            //only adds patients who have already arrived
            while (!arrivals.isEmpty()
                    && arrivals.peek().getArrivalMinute() <= currentMinute) {

                waitingLine.insert(arrivals.dequeue());
            }

            PatientRecord patient = waitingLine.delMin();

            patient.markTreated(currentMinute);
            //collects waiting times for each urgency level
            int level = patient.getUrgencyLevel();
            int wait = patient.getWaitingMinutes();

            patientCounts[level]++;
            totalWaiting[level] += wait;
            longestWaiting[level] = Math.max(longestWaiting[level], wait);

            System.out.println(patient.getFullName()
                    + " - Waiting time: " + patient.getWaitingMinutes());

            currentMinute += treatmentDuration;
        }

        System.out.println("\n--- WAITING TIME STATISTICS ---");

        for (int level = 1; level <= 5; level++) {
            if (patientCounts[level] > 0) {
                double average = (double) totalWaiting[level]
                        / patientCounts[level];

                System.out.printf(
                        "Urgency %d | Patients: %d | Average: %.2f | Max: %d%n",
                        level, patientCounts[level],
                        average, longestWaiting[level]
                );
            }
        }

    }
}