package LINKEDLIST;
import java.util.*;

// ✅ Class for implementing Doubly Linked List
class DoubleLL {

    // ✅ Inner class to define a node of doubly linked list
    class Node {
        int data;     // Stores the value
        Node next;    // Points to the next node
        Node prev;    // Points to the previous node

        // Constructor to initialize node
        Node(int data) {
            this.data = data;
        }
    }

    // Head points to the first node
    // Tail points to the last node
    Node head;
    Node tail;

    // 1️⃣ INSERT at BEGINNING
    public void insertAtBeginning(int data) {
        Node newNode = new Node(data);  // Create a new node with given data

        if (head == null) {  // If list is empty
            head = tail = newNode;  // Both head and tail point to new node
        } else {
            newNode.next = head;   // New node points to old head
            head.prev = newNode;   // Old head points back to new node
            head = newNode;        // Update head to new node
        }
    }

    // 2️⃣ INSERT at END
    public void insertAtEnd(int data) {
        Node newNode = new Node(data);  // Create a new node

        if (tail == null) {  // If list is empty
            head = tail = newNode;
        } else {
            tail.next = newNode;   // Old tail points to new node
            newNode.prev = tail;   // New node points back to old tail
            tail = newNode;        // Update tail to new node
        }
    }

    // 3️⃣ INSERT at a SPECIFIC POSITION (0-based)
    public void insertAtPosition(int position, int data) {
        if (position == 0) {         // If position is 0
            insertAtBeginning(data); // Use insertAtBeginning
            return;
        }

        Node newNode = new Node(data); // Create new node
        Node current = head;
        int index = 0;

        // Traverse until we reach the desired position
        while (current != null && index < position) {
            current = current.next;
            index++;
        }

        if (current == null) {   // If position is beyond last node
            insertAtEnd(data);   // Add at the end
        } else {
            Node prevNode = current.prev;

            // Update all pointers to insert newNode
            prevNode.next = newNode;
            newNode.prev = prevNode;

            newNode.next = current;
            current.prev = newNode;
        }
    }

    // 4️⃣ DELETE from BEGINNING
    public void deleteFromBeginning() {
        if (head == null) return;  // If list is empty, do nothing

        if (head == tail) {        // If only one node
            head = tail = null;
        } else {
            head = head.next;      // Move head to next node
            head.prev = null;      // Set new head's prev to null
        }
    }

    // 5️⃣ DELETE from END
    public void deleteFromEnd() {
        if (tail == null) return;  // If empty

        if (head == tail) {        // Only one node
            head = tail = null;
        } else {
            tail = tail.prev;      // Move tail to previous node
            tail.next = null;      // Set new tail's next to null
        }
    }

    // 6️⃣ DELETE a NODE by VALUE
    public void deleteByValue(int value) {
        Node current = head;

        // Traverse until the node is found
        while (current != null && current.data != value) {
            current = current.next;
        }

        if (current == null) return; // Value not found

        if (current == head) {
            deleteFromBeginning();  // If first node, use helper
        } else if (current == tail) {
            deleteFromEnd();        // If last node
        } else {
            // Remove node by updating pointers
            current.prev.next = current.next;
            current.next.prev = current.prev;
        }
    }

    // 7️⃣ PRINT FORWARD (left ➡️ right)
    public void printForward() {
        Node current = head;
        System.out.print("Forward: ");
        while (current != null) {
            System.out.print(current.data + " ");  // Print current value
            current = current.next;                // Move to next node
        }
        System.out.println();
    }

    // 8️⃣ PRINT REVERSE (right ⬅️ left)
    public void printReverse() {
        Node current = tail;
        System.out.print("Reverse: ");
        while (current != null) {
            System.out.print(current.data + " ");  // Print current value
            current = current.prev;                // Move to previous node
        }
        System.out.println();
    }

    // 9️⃣ SEARCH a VALUE in the list
    public boolean search(int value) {
        Node current = head;
        while (current != null) {
            if (current.data == value) return true;  // Found
            current = current.next;
        }
        return false;  // Not found
    }

    // 🔟 GET the SIZE of the list
    public int size() {
        int count = 0;
        Node current = head;

        while (current != null) {
            count++;              // Increase count for each node
            current = current.next;
        }
        return count;
    }

    // ✅ MAIN METHOD to test all operations
    public static void main(String[] args) {
        // Create an object of the DoubleLL class
        DoubleLL dll = new DoubleLL();

        // Inserting elements
        dll.insertAtEnd(10);          // List: 10
        dll.insertAtBeginning(5);     // List: 5 10
        dll.insertAtEnd(20);          // List: 5 10 20
        dll.insertAtPosition(1, 7);   // List: 5 7 10 20

        dll.printForward();           // Forward: 5 7 10 20
        dll.printReverse();           // Reverse: 20 10 7 5

        // Deleting nodes
        dll.deleteFromBeginning();    // Remove 5 → List: 7 10 20
        dll.deleteFromEnd();          // Remove 20 → List: 7 10
        dll.deleteByValue(7);         // Remove 7 → List: 10

        dll.printForward();           // Forward: 10

        // Size and Search
        System.out.println("Size: " + dll.size());                // Size: 1
        System.out.println("Search 10: " + dll.search(10));       // true
        System.out.println("Search 99: " + dll.search(99));       // false
    }
}
