package hospital;

public class PriorityPractice {

    public static void main(String[] args) {

        int[] priorities = {4, 2, 5, 1, 3};
        int activeCount = priorities.length;

        while (activeCount > 0) {

            int bestIndex = 0;

            //finds the highest priority
            for (int i = 1; i < activeCount; i++) {
                if (priorities[i] < priorities[bestIndex]) {
                    bestIndex = i;
                }
            }

            System.out.println(priorities[bestIndex]);

            //removes the selected element
            for (int i = bestIndex; i < activeCount - 1; i++) {
                priorities[i] = priorities[i + 1];
            }

            activeCount--;
        }
    }
}