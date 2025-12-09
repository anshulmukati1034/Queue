public class Q3_ImplementQueueUsingLinkedList {

    // Node of linked list
    static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static class MyQueue {
        Node front; // head
        Node rear;  // tail
        int size;

        public MyQueue() {
            this.front = null;
            this.rear = null;
            this.size = 0;
        }

        // enqueue: O(1)
        public void enqueue(int x) {
            Node newNode = new Node(x);

            if (rear == null) { // queue is empty
                front = rear = newNode;
            } else {
                rear.next = newNode;
                rear = newNode;
            }
            size++;
        }

        // dequeue: O(1)
        public int dequeue() {
            if (isEmpty()) {
                System.out.println("Queue is empty!");
                return -1;
            }

            int value = front.data;
            front = front.next;

            if (front == null) {  // queue becomes empty
                rear = null;
            }

            size--;
            return value;
        }

        // peek: O(1)
        public int peek() {
            if (isEmpty()) {
                System.out.println("Queue is empty!");
                return -1;
            }
            return front.data;
        }

        public boolean isEmpty() {
            return front == null;
        }

        public int size() {
            return size;
        }
    }

    public static void main(String[] args) {
        MyQueue q = new MyQueue();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        System.out.println(q.peek());    // 10
        System.out.println(q.dequeue()); // 10
        System.out.println(q.isEmpty()); // false
        System.out.println(q.dequeue()); // 20
        System.out.println(q.dequeue()); // 30
        System.out.println(q.isEmpty()); // true
    }
}
