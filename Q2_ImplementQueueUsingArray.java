public class Q2_ImplementQueueUsingArray {

    static class MyQueue {
        int[] arr;
        int front;
        int rear;
        int size;
        int capacity;

        public MyQueue(int capacity) {
            this.capacity = capacity;
            arr = new int[capacity];
            front = 0;
            rear = -1;
            size = 0;
        }

        // enqueue: O(1)
        public void enqueue(int x) {
            if (isFull()) {
                System.out.println("Queue is full!");
                return;
            }
            rear++;
            arr[rear] = x;
            size++;
        }

        // dequeue: O(1)
        public int dequeue() {
            if (isEmpty()) {
                System.out.println("Queue is empty!");
                return -1;
            }
            int removed = arr[front];
            front++;
            size--;
            return removed;
        }

        // front element: O(1)
        public int peek() {
            if (isEmpty()) {
                System.out.println("Queue is empty!");
                return -1;
            }
            return arr[front];
        }

        public boolean isEmpty() {
            return size == 0;
        }

        public boolean isFull() {
            return size == capacity;
        }
    }

    public static void main(String[] args) {
        MyQueue queue = new MyQueue(5);

        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);

        System.out.println(queue.peek());     // 1
        System.out.println(queue.dequeue());  // 1
        System.out.println(queue.isEmpty());  // false
    }
}
