import java.util.*;

class Q15_ImplementationofDequeUsingJCF {
    Deque<Integer> dq = new ArrayDeque<>();

    // Push element on top
    public void push(int x) {
        dq.addLast(x);     // insert at end
    }

    // Pop element from top
    public int pop() {
        if (dq.isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        return dq.removeLast();  
    }

    // Peek top element
    public int peek() {
        if (dq.isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        return dq.peekLast();
    }

    // Check if empty
    public boolean isEmpty() {
        return dq.isEmpty();
    }

    // Size
    public int size() {
        return dq.size();
    }
}

public class Q16_StackImplementationUsingDeque {
    public static void main(String[] args) {

        Q15_ImplementationofDequeUsingJCF st = new Q15_ImplementationofDequeUsingJCF();
        st.push(10);
        st.push(20);
        st.push(30);

        System.out.println(st.peek()); // 30
        System.out.println(st.pop());  // 30
        System.out.println(st.peek()); // 20

        System.out.println(st.isEmpty()); // false
        System.out.println(st.size());    // 2
    }
}
