import java.util.Arrays;

public class DataStructures {

    // =====================================================================
    // 1. STACK - LIFO (Last In First Out)
    // =====================================================================
    static class Stack {
        private int[] data;
        private int top;
        private int capacity;
        private int opCount; // counts total operations

        public Stack(int capacity) {
            this.capacity = capacity;
            this.data = new int[capacity];
            this.top = -1;
            this.opCount = 0;
        }

        public void push(int value) {
            opCount = 0; // reset per operation
            if (top == capacity - 1) {
                System.out.println("[PUSH " + value + "] Stack penuh!");
                return;
            }
            data[++top] = value;
            opCount++; // 1 step: write to data[top]
            System.out.println("[PUSH " + value + "] Step: " + opCount + " | top=" + top + " => O(1)");
        }

        public int pop() {
            opCount = 0;
            if (isEmpty()) {
                System.out.println("[POP] Stack kosong!");
                return -1;
            }
            int removed = data[top--];
            opCount++; // 1 step: read from data[top]
            System.out.println("[POP " + removed + "]  Step: " + opCount + " | top=" + top + " => O(1)");
            return removed;
        }

        public boolean isEmpty() {
            return top == -1;
        }

        public void display() {
            if (isEmpty()) {
                System.out.println("Stack kosong.");
                return;
            }
            int steps = 0;
            System.out.print("[DISPLAY] ");
            for (int i = top; i >= 0; i--) {
                System.out.print(data[i]);
                if (i > 0) System.out.print(" -> ");
                steps++;
            }
            System.out.println(" | Steps: " + steps + " (n=" + (top + 1) + ") => O(n)");
        }
    }

    // =====================================================================
    // 2. QUEUE - FIFO (First In First Out)
    // =====================================================================
    static class Queue {
        private int[] data;
        private int front, rear, size, capacity;

        public Queue(int capacity) {
            this.capacity = capacity;
            this.data = new int[capacity];
            this.front = 0;
            this.rear = -1;
            this.size = 0;
        }

        public void enqueue(int value) {
            if (size == capacity) {
                System.out.println("Queue penuh! Tidak bisa enqueue " + value);
                return;
            }
            rear = (rear + 1) % capacity;
            data[rear] = value;
            size++;
            System.out.println("Enqueue: " + value);
        }

        public int dequeue() {
            if (isEmpty()) {
                System.out.println("Queue kosong! Tidak bisa dequeue.");
                return -1;
            }
            int removed = data[front];
            front = (front + 1) % capacity;
            size--;
            System.out.println("Dequeue: " + removed);
            return removed;
        }

        public boolean isEmpty() {
            return size == 0;
        }

        public void display() {
            if (isEmpty()) {
                System.out.println("Queue kosong.");
                return;
            }
            System.out.print("Isi Queue (front -> rear): ");
            for (int i = 0; i < size; i++) {
                System.out.print(data[(front + i) % capacity]);
                if (i < size - 1) System.out.print(" -> ");
            }
            System.out.println();
        }
    }

    // =====================================================================
    // 3. QUICK SORT
    // =====================================================================
    static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(arr, low, high);
            quickSort(arr, low, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, high);
        }
    }

    static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    // =====================================================================
    // MAIN
    // =====================================================================
    public static void main(String[] args) {

        // STACK
        System.out.println("===== STACK - LIFO =====");
        System.out.println("--- Push ---");
        Stack stack = new Stack(10);
        int[] stackData = {10, 20, 30, 40, 50, 60, 70, 80};
        for (int val : stackData) stack.push(val);

        System.out.println("\nIsi Stack sebelum POP:");
        stack.display();

        System.out.println("\n--- Pop ---");
        stack.pop();
        stack.pop();
        stack.pop();

        System.out.println("\nIsi Stack sesudah POP:");
        stack.display();

        // QUEUE
        System.out.println("\n===== QUEUE - FIFO =====");
        Queue queue = new Queue(10);
        int[] queueData = {5, 15, 25, 35, 45, 55, 65, 75};
        for (int val : queueData) queue.enqueue(val);
        System.out.println("\nIsi Queue sebelum DEQUEUE:");
        queue.display();
        queue.dequeue();
        queue.dequeue();
        queue.dequeue();
        System.out.println("\nIsi Queue sesudah DEQUEUE:");
        queue.display();

        // QUICK SORT
        System.out.println("\n===== QUICK SORT =====");
        int[] arr = {64, 12, 93, 37, 8, 51, 77, 29};
        System.out.println("Sebelum: " + Arrays.toString(arr));
        quickSort(arr, 0, arr.length - 1);
        System.out.println("Sesudah: " + Arrays.toString(arr));
    }
}