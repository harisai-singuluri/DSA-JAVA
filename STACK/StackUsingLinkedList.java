package STACK;
import java.util.*;
public class StackUsingLinkedList {
    class Node{
        int data;
        Node next;
        //constructor to create a node
        Node(int data){
            this.data = data;
            this.next = null;
            }
        }
        private Node top;
        //constructor to initialize stack
        public StackUsingLinkedList(){
         top = null;
        }
        //PUSH - add element to top
        public void push(int data){
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
        }
        //pop = remove and return top element
        public int pop(){
            if(isEmpty()){
                System.out.println("empty stack");
                return -1;
            }
            // if ll = 30 <- 40 <- 50 <- 90
            // here top = 30;
            //in linkedlist head = top. 
            int removed = top.data;
            top = top.next;
            return removed;
        }
        //peek -return the top element
        public int peek(){
            if(isEmpty()){
                System.out.println("empty stack");
                return -1;
            }
            return top.data;
        } 
        //chaeck stack
        public boolean isEmpty(){
            return top == null;
        }
        //print the stack
        public void print(){
            if(isEmpty()){
                System.out.println("empty stack");
                return;
        }
        Node curr = top;
        while(curr != null){
            System.out.println(curr.data);
            curr = curr.next;
        }

    }
    //Main method to test the stack
    public static void main(String[] args) {
        StackUsingLinkedList stack = new StackUsingLinkedList();
       // to write above line we must write consructor for stack class and it wrote already in above***
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.print();  

        System.out.println("Top element is: " + stack.peek()); // 30

        System.out.println("Popped: " + stack.pop()); // 30
        stack.print();  
        System.out.println("Is stack empty? " + stack.isEmpty()); // false

        stack.pop(); // 20
        stack.pop(); // 10
        stack.pop(); // Underflow message

        System.out.println("Is stack empty? " + stack.isEmpty()); 

}
}