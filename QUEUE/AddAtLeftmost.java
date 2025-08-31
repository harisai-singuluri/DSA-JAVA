package STACK;

import java.util.Deque;
import java.util.LinkedList;

public class AddAtLeftmost {

    // Add an element at the front (leftmost position) of the queue
    public static void addAtFront(Deque<Integer> queue, int value) {
        queue.addFirst(value); // ✅ Inserts at front
    }

    // Print the queue
    public static void printQueue(Deque<Integer> queue) {
        for (int item : queue) {
            System.out.print(item + " → ");
        }
        System.out.println("null");
    }

    // Main method
    public static void main(String[] args) {
        Deque<Integer> queue = new LinkedList<>();

        // Normal enqueue at rear
        queue.addLast(10);
        queue.addLast(20);
        queue.addLast(30);

        System.out.print("Original Queue: ");
        printQueue(queue);  // Output: 10 → 20 → 30 → null

        // Insert 99 at front (leftmost)
        addAtFront(queue, 99);

        System.out.print("Queue after inserting 99 at front: ");
        printQueue(queue);  // Output: 99 → 10 → 20 → 30 → null
    }
}
