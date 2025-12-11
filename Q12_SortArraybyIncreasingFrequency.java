import java.util.HashMap;
import java.util.PriorityQueue;

public class Q12_SortArraybyIncreasingFrequency {
    public static int[] frequencySort(int[] nums) {

        // Step 1: Count frequency using HashMap
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int n : nums) {
            map.put(n, map.getOrDefault(n, 0) + 1);
        }

        // Step 2: Min Heap : sort by (freq ASC) then (value DESC)
        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a, b) -> {
                if (map.get(a).equals(map.get(b))) {
                    return b - a; // value DESC
                }
                return map.get(a) - map.get(b); // frequency ASC
            }
        );

        // Step 3: Add all elements into heap
        for (int n : nums) {
            pq.add(n);
        }

        // Step 4: Remove in sorted order into result
        int[] ans = new int[nums.length];
        int i = 0;

        while (!pq.isEmpty()) {
            ans[i++] = pq.poll();
        }

        return ans;
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 2, 2, 2, 3};
        int[] result = frequencySort(nums);

        // Print result
        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}
