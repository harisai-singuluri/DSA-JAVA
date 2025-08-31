package STACK;
import java.util.*;
public class QueueReverse {

    // Method to reverse the queue
    public static void reverseQueue(Queue<Integer> queue) {
        Stack<Integer> stack = new Stack<>();

        // Dequeue all items and push into stack
        while (!queue.isEmpty()) {
            stack.push(queue.remove());
        }

        // Pop from stack and enqueue back
        while (!stack.isEmpty()) {
            queue.add(stack.pop());
        }
    }

    // Method to print the queue
    public static void printQueue(Queue<Integer> queue) {
        for (int item : queue) {
            System.out.print(item + " -> ");
        }
        System.out.println("null");
    }

    // Main method
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();

        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);

        System.out.print("Original Queue: ");
        printQueue(queue);

        reverseQueue(queue);

        System.out.print("Reversed Queue: ");
        printQueue(queue);
    }
}
