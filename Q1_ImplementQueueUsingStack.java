import java.util.Stack;

public class Q1_ImplementQueueUsingStack {

    public static Stack<Integer> s1 = new Stack<>();
    public static Stack<Integer> s2 = new Stack<>();

    // enqueue: O(1)
    public static void push(int x) {
        s1.push(x);
    }

    // dequeue: amortized O(1)
    public static int pop() {
        if (empty()) {
            System.out.println("Queue is empty!");
            return -1;  // or throw exception
        }

        if (s2.isEmpty()) {
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
        }
        return s2.pop();
    }

    // peek: amortized O(1)
    public static int peek() {
        if (empty()) {
            System.out.println("Queue is empty!");
            return -1;  // or throw exception
        }

        if (s2.isEmpty()) {
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
        }
        return s2.peek();
    }

    public static boolean empty() {
        return s1.isEmpty() && s2.isEmpty();
    }

    public static void main(String[] args) {
        push(1);
        push(2);
        push(3);

        System.out.println(peek());  // 1
        System.out.println(pop());   // 1
        System.out.println(empty()); // false
    }
}
