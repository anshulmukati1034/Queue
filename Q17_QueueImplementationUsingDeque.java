import java.util.*;

class Q17_QueueImplementationUsingDeque {
    Deque<Integer> dq = new ArrayDeque<>();

    // Add element to rear
    public void enqueue(int x) {
        dq.addLast(x);
    }

    // Remove element from front
    public int dequeue() {
        if (dq.isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        return dq.removeFirst();
    }

    // Front element
    public int front() {
        if (dq.isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        return dq.peekFirst();
    }

    // Check empty
    public boolean isEmpty() {
        return dq.isEmpty();
    }

    // Size
    public int size() {
        return dq.size();
    }

    public static void main(String[] args) {
        Q17_QueueImplementationUsingDeque q = new Q17_QueueImplementationUsingDeque();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        System.out.println(q.front()); // 10
        System.out.println(q.dequeue()); // 10
        System.out.println(q.front()); // 20

        System.out.println(q.isEmpty()); // false
        System.out.println(q.size()); // 2
    }
}
