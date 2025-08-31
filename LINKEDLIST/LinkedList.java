package LINKEDLIST;

public class LinkedList {

    // Node class
    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head = null;
    public static int size = 0;

    // ➤ Add at beginning
    public void addFirst(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
        size++;
    }

    // ➤ Add at end
    public void addLast(int data) {
        Node newNode = new Node(data);
        size++;

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    // ➤ Add at specific index
    public void addAtIndex(int index, int data) {
        if (index < 0 || index > size) {
            System.out.println("Invalid index");
            return;
        }

        if (index == 0) {
            addFirst(data);
            return;
        }

        Node newNode = new Node(data);
        Node temp = head;
        int i = 0;

        while (i < index - 1) {
            temp = temp.next;
            i++;
        }

        newNode.next = temp.next;
        temp.next = newNode;
        size++;
    }

    // ➤ Remove first node
    public int removeFirst() {
        if (head == null) {
            System.out.println("List is empty");
            return -1;
        }

        int val = head.data;
        head = head.next;
        size--;
        return val;
    }

    // ➤ Remove last node
    public int removeLast() {
        if (head == null) {
            System.out.println("List is empty");
            return -1;
        }

        if (head.next == null) {
            int val = head.data;
            head = null;
            size--;
            return val;
        }

        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }

        int val = temp.next.data;
        temp.next = null;
        size--;
        return val;
    }

    // ➤ Remove node at specific index
    public int removeAtIndex(int index) {
        if (index < 0 || index >= size) {
            System.out.println("Invalid index");
            return -1;
        }

        if (index == 0) {
            return removeFirst();
        }

        Node temp = head;
        int i = 0;

        while (i < index - 1) {
            temp = temp.next;
            i++;
        }

        int val = temp.next.data;
        temp.next = temp.next.next;
        size--;
        return val;
    }

    // ➤ Print the linked list
    public void printList() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // ➤ Get size
    public int getSize() {
        return size;
    }

    // ✅ MAIN method to test all operations
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();

        // Add nodes
        ll.addFirst(30);      // List: 30
        ll.addFirst(20);      // List: 20 -> 30
        ll.addFirst(10);      // List: 10 -> 20 -> 30
        ll.addLast(40);       // List: 10 -> 20 -> 30 -> 40
        ll.addAtIndex(2, 25); // List: 10 -> 20 -> 25 -> 30 -> 40

        System.out.print("Linked List: ");
        ll.printList();       // Output: 10 -> 20 -> 25 -> 30 -> 40 -> null

        // Remove operations
        ll.removeFirst();     // Removes 10
        ll.removeLast();      // Removes 40
        ll.removeAtIndex(1);  // Removes 25

        System.out.print("After Deletions: ");
        ll.printList();       // Output: 20 -> 30 -> null

        System.out.println("Size: " + ll.getSize()); // Output: 2
    }
}
