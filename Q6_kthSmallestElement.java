import java.util.PriorityQueue;

public class Q6_kthSmallestElement {
    public static int kthSmallest(int[] nums, int k) {

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(
            (a, b) -> b - a   // max-heap
        );

        for (int num : nums) {
            maxHeap.offer(num);

            if (maxHeap.size() > k) {
                maxHeap.poll();  // remove largest
            }
        }

        return maxHeap.peek();  // kth smallest
    }

    public static void main(String[] args) {
        int[] nums = {3, 2, 1, 5, 6, 4};
        int k = 2;
        System.out.println(kthSmallest(nums, k));  // Output: 2
    }
}
