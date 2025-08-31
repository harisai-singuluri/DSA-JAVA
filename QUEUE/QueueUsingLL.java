package QUEUE;
import java.util.*;
public class QueueUsingLL {
   static class Node {
        int data;
        Node next;
        Node(int data){
            this.data = data;
            this.next = null;
        }
    }
   static class Queue{
    static Node head = null;
    static Node tail =  null;
    public static boolean isEmpty() {
        return head == null && tail == null;
    }
    //add
    public static void add(int data){
        Node newNode = new Node(data);
        if(isEmpty()){
            head = tail = newNode;
            return;
        }
        else{
            tail.next = newNode;
            tail = newNode;
        }
    }
    //remove 
    public static int Remove(){
        if(isEmpty()) {
            System.out.println("EMPTY QUEUE");
            return -1;  
        }
        else{
           int front = head.data;
           head = head.next;
           if(head == null){
            tail = null;
           }
           return front;
        }
    }
    //peek
    public static int peek(){
        if(isEmpty()) {
            System.out.println("EMPTY QUEUE");
            return -1; 
   } else{
    return head.data;
   }
}
public static void printQueue() {
    Node temp = head;
    while (temp != null) {
        System.out.print(temp.data + " -> ");
        temp = temp.next;
    }
    System.out.println("null");
}
}
public static void main(String[] args){
  Queue q = new Queue();
  q.add(1);
  q.add(2);
  q.add(3);
  q.printQueue();
  System.out.println(q.peek());
System.out.println(q.Remove());
q.printQueue();
}
   }