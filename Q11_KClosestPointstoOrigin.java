import java.util.*;

public class Q11_KClosestPointstoOrigin {
    public static int[][] kClosest(int[][] points, int k) {

        // Max-heap: compare by distance descending
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> (b[0] - a[0])   // compare distance
        );

        for (int[] p : points) {
            int x = p[0];
            int y = p[1];
            int dist = x * x + y * y;

            pq.offer(new int[]{dist, x, y});

            if (pq.size() > k) {
                pq.poll(); // remove farthest point
            }
        }

        // build answer
        int[][] ans = new int[k][2];
        int i = 0;

        while (!pq.isEmpty()) {
            int[] top = pq.poll();
            ans[i][0] = top[1]; // x
            ans[i][1] = top[2]; // y
            i++;
        }

        return ans;
    }

    public static void main(String[] args) {
        int[][] points = {{3, 3}, {5, -1}, {-2, 4}};
        int k = 2;
        int[][] result = kClosest(points, k);

        // Print result
        for (int[] point : result) {
            System.out.print("[" + point[0] + ", " + point[1] + "] ");
        }
    }
}
