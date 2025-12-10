import java.util.PriorityQueue;

public class Q8_SortaKSortedArray {
    public static int[] sortKSortedArray(int[] arr, int k) {

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int n = arr.length;
        int index = 0;

        // Step 1: Insert first k+1 elements
        for (int i = 0; i <= k && i < n; i++) {
            pq.offer(arr[i]);
        }

        // Step 2: Pop smallest, push next element
        for (int i = k + 1; i < n; i++) {
            arr[index++] = pq.poll();
            pq.offer(arr[i]);
        }

        // Step 3: Empty the heap
        while (!pq.isEmpty()) {
            arr[index++] = pq.poll();
        }

        return arr;
    }

    public static void main(String[] args) {
        int[] arr = {3, 2, 1, 5, 4, 6, 8, 7, 9};
        int k = 2;
        int[] sortedArr = sortKSortedArray(arr, k);

        // Print sorted array
        for (int num : sortedArr) {
            System.out.print(num + " ");
        }
    }
}


