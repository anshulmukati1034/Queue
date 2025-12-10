 import java.util.*;

public class Q9_KClosetNumber {

    public static List<Integer> findClosestElements(int[] arr, int k, int x) {

        // Max-heap: larger difference at top
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> b[0] - a[0]   // sort by difference DESC
        );

        for (int num : arr) {
            int diff = Math.abs(num - x);

            pq.offer(new int[]{diff, num});

            if (pq.size() > k) {
                pq.poll();    // remove farthest number
            }
        }

        // Extract k closest numbers
        List<Integer> ans = new ArrayList<>();
        while (!pq.isEmpty()) {
            ans.add(pq.poll()[1]);
        }

        Collections.sort(ans);  // final output sorted
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int k = 4;
        int x = 3;

        List<Integer> result = findClosestElements(arr, k, x);
        System.out.println(result);  // Output: [1, 2, 3, 4]
    }

}
