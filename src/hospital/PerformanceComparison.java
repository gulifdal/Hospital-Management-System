package hospital;

import edu.princeton.cs.algs4.Queue;
import edu.princeton.cs.algs4.MinPQ;
import java.util.Random;

public class PerformanceComparison {

    public static void main(String[] args) {

        int[] datasetSizes = {100, 1000, 10000};

        for (int size : datasetSizes) {

            for (int trial = 1; trial <= 3; trial++) {

                System.out.println("Trial: " + trial);
                compareSize(size);
                System.out.println();
            }
        }
    }

    private static void compareSize(int size) {



        int[] values = new int[size];
        Random random = new Random(2026);

        for (int i = 0; i < values.length; i++) {
            values[i] = random.nextInt(5) + 1;
        }

        Queue<Integer> fifo = new Queue<>();
        MinPQ<Integer> priority = new MinPQ<>();

        long fifoStart = System.nanoTime();

        for (int value : values) {
            fifo.enqueue(value);
        }

        while (!fifo.isEmpty()) {
            fifo.dequeue();
        }

        long fifoTime = System.nanoTime() - fifoStart;

        long priorityStart = System.nanoTime();

        for (int value : values) {
            priority.insert(value);
        }

        while (!priority.isEmpty()) {
            priority.delMin();
        }

        long priorityTime = System.nanoTime() - priorityStart;

        System.out.println("Dataset size: " + values.length);
        System.out.println("FIFO time: " + fifoTime + " ns");
        System.out.println("Priority queue time: " + priorityTime + " ns");
    }
}