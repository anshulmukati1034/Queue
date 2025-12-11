import java.util.PriorityQueue;

public class Q13_MinimumCostofRopes {

    public static int minCost(int[] arr) {

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        
        // Put all ropes into min-heap
        for (int x : arr) {
            pq.add(x);
        }

        int cost = 0;

        // Keep combining smallest two ropes
        while (pq.size() > 1) {
            int a = pq.poll();   // smallest
            int b = pq.poll();   // second smallest

            int sum = a + b;     // cost of this merge
            cost += sum;         // add to total cost

            pq.add(sum);         // push merged rope back
        }

        return cost;
    }

    public static void main(String[] args) {
        int[] ropes = {4, 3, 2, 6};
        int result = minCost(ropes);

        // Print result
        System.out.println("Minimum cost to connect ropes: " + result);
    }
}
