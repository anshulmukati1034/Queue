import java.util.Deque;
import java.util.ArrayDeque;

public class Q15_ImplementationofDequeUsingJavaJCF {
      public static void main(String[] args) {

        Deque<Integer> dq = new ArrayDeque<>();

        // Insert at front
        dq.addFirst(10);
        dq.addFirst(20);

        // Insert at rear
        dq.addLast(30);
        dq.addLast(40);

        System.out.println("Deque: " + dq);

        // Remove from front
        System.out.println("removeFirst(): " + dq.removeFirst());

        // Remove from rear
        System.out.println("removeLast(): " + dq.removeLast());

        System.out.println("Deque after removals: " + dq);

        // Peek first / last
        System.out.println("peekFirst(): " + dq.peekFirst());
        System.out.println("peekLast(): " + dq.peekLast());

        // Check empty
        System.out.println("Is Empty? " + dq.isEmpty());

        // Size
        System.out.println("Size: " + dq.size());
    }
}
