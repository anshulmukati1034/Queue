import java.util.*;

public class Q5_QueueReversal {

    public static Queue<Integer> reverseQueue(Queue<Integer> q) {
        Stack<Integer> stack = new Stack<>();

        // Step 1: Move queue to stack
        while (!q.isEmpty()) {
            stack.push(q.poll());
        }

        // Step 2: Move stack back to queue
        while (!stack.isEmpty()) {
            q.offer(stack.pop());
        }

        return q;
    }

    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.offer(1);
        q.offer(2);
        q.offer(3);
        q.offer(4);
        q.offer(5);

        System.out.println("Original Queue: " + q);
        reverseQueue(q);
        System.out.println("Reversed Queue: " + q);
    }
}
