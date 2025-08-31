package QUEUE;

import java.util.*;

public class addleftmost {

    public static void addAtFront(Deque<Integer> queue, int value) {
        queue.addFirst(value);
    }

    public static void printQueue(Deque<Integer> queue) {
        for (int item : queue) {
            System.out.print(item + " → ");
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Deque<Integer> queue = new LinkedList<>();
        queue.addLast(10);
        queue.addLast(20);
        queue.addLast(30);

        System.out.print("Original Queue: ");
        printQueue(queue);

        addAtFront(queue, 99);

        System.out.print("Queue after inserting 99 at front: ");
        printQueue(queue);
    }
}

