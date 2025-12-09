class Q4_CircularQueueUsingArray {

    int[] arr;
    int front;
    int rear;
    int size;
    int capacity;

    public Q4_CircularQueueUsingArray(int k) {
        arr = new int[k];
        capacity = k;
        front = 0;
        rear = -1;
        size = 0;
    }

    // Insert: O(1)
    public boolean enQueue(int value) {
        if (isFull()) return false;

        rear = (rear + 1) % capacity;
        arr[rear] = value;
        size++;
        return true;
    }

    // Delete: O(1)
    public boolean deQueue() {
        if (isEmpty()) return false;

        front = (front + 1) % capacity;
        size--;
        return true;
    }

    // Front element
    public int Front() {
        if (isEmpty()) return -1;
        return arr[front];
    }

    // Rear element
    public int Rear() {
        if (isEmpty()) return -1;
        return arr[rear];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    public static void main(String[] args) {
        Q4_CircularQueueUsingArray circularQueue = new Q4_CircularQueueUsingArray(3);

        System.out.println(circularQueue.enQueue(1));  // true
        System.out.println(circularQueue.enQueue(2));  // true
        System.out.println(circularQueue.enQueue(3));  // true
        System.out.println(circularQueue.enQueue(4));  // false, queue is full

        System.out.println(circularQueue.Rear());      // 3
        System.out.println(circularQueue.isFull());    // true

        System.out.println(circularQueue.deQueue());    // true
        System.out.println(circularQueue.enQueue(4));  // true
        System.out.println(circularQueue.Rear());      // 4
    }
}
