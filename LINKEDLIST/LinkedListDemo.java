package LINKEDLIST;
import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        // Step 1: Create a LinkedList of integers
        LinkedList<Integer> list = new LinkedList<>();

        // Step 2: Add elements to the list
        list.add(10);     // add to end
        list.add(20);
        list.add(30);

        // Step 3: Add elements at the beginning and end
        list.addFirst(5);   // now 5 is at beginning
        list.addLast(40);   // now 40 is at end

        // Step 4: Print the list
        System.out.println("LinkedList: " + list);  // [5, 10, 20, 30, 40]

        // Step 5: Access elements
        System.out.println("First Element: " + list.getFirst()); // 5
        System.out.println("Last Element: " + list.getLast());   // 40
        System.out.println("Element at index 2: " + list.get(2)); // 20

        // Step 6: Remove elements
        list.removeFirst();    // removes 5
        list.removeLast();     // removes 40
        list.remove(1);        // removes index 1 (was 20)

        System.out.println("After removals: " + list); // [10, 30]

        // Step 7: Check size and if empty
        System.out.println("Size: " + list.size());       // 2
        System.out.println("Is Empty? " + list.isEmpty()); // false
    }
}
