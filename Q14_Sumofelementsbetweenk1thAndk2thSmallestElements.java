import java.util.PriorityQueue;

public class Q14_Sumofelementsbetweenk1thAndk2thSmallestElements {
     public static long sumBetweenTwoKth(long A[], long N, long K1, long K2) {

        long countToSum = K2 - K1 - 1;
        if (countToSum <= 0) return 0;

        PriorityQueue<Long> pq = new PriorityQueue<>();

        for (long x : A) pq.add(x);

        for (long i = 0; i < K1; i++) {
            if (!pq.isEmpty()) pq.poll();
            else return 0; 
        }

        long sum = 0;
        for (long i = 0; i < countToSum; i++) {
            if (!pq.isEmpty()) sum += pq.poll();
            else break;
        }

        return sum;
    }

    public static void main(String[] args) {
        long[] arr = {1, 3, 12, 5, 15, 11};
        long N = arr.length;
        long K1 = 3;
        long K2 = 6;

        long result = sumBetweenTwoKth(arr, N, K1, K2);

        // Print result
        System.out.println("Sum of elements between " + K1 + "th and " + K2 + "th smallest elements: " + result);
    }
}
