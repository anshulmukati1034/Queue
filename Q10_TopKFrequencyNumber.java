import java.util.*;

public class Q10_TopKFrequencyNumber {
    public static int[] topKFrequent(int[] nums, int k) {

        // Step 1: Count frequency
        HashMap<Integer, Integer> freq = new HashMap<>();
        for (int n : nums) {
            freq.put(n, freq.getOrDefault(n, 0) + 1);
        }

        // Step 2: Min-heap storing (frequency, number)
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> a[0] - b[0]   // smallest freq at top
        );

        // Step 3: Insert into heap; maintain size k
        for (int key : freq.keySet()) {
            pq.offer(new int[]{freq.get(key), key});

            if (pq.size() > k) {
                pq.poll();     // remove least frequent
            }
        }

        // Step 4: Extract result
        int[] ans = new int[k];
        int i = 0;
        while (!pq.isEmpty()) {
            ans[i++] = pq.poll()[1];
        }

        return ans;
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 1, 2, 2, 3};
        int k = 2;
        int[] result = topKFrequent(nums, k);

        // Print result
        for (int num : result) {
            System.out.print(num + " ");
        }
    }

}
