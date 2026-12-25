package hospital;

import edu.princeton.cs.algs4.MaxPQ;
import edu.princeton.cs.algs4.Insertion;

public class ReportPractice {

    public static void main(String[] args) {

        Integer[] waitingMinutes = {12, 5, 28, 9, 16};

        MaxPQ<Integer> longestWaits = new MaxPQ<>();

        for (int minutes : waitingMinutes) {
            longestWaits.insert(minutes);
        }

        //finds the longest waiting times
        System.out.println("Longest wait: " + longestWaits.delMax());
        System.out.println("Second longest wait: " + longestWaits.delMax());

        //sorts waiting times from lowest to highest
        Insertion.sort(waitingMinutes);

        System.out.println("Sorted waiting times:");

        for (int minutes : waitingMinutes) {
            System.out.println(minutes);
        }
    }
}