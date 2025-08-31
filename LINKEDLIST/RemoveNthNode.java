package LINKEDLIST;
import java.util.*;
public class RemoveNthNode {
    static class Node {
        int data;
        Node next;
     Node(int data){
            this.data = data;
        }
    }
    public static Node RemoveNthNODE(Node head,int n){
        //to find the length
        int length = 0;
        Node temp = head;
        while(temp != null){
            temp = temp.next;
            length++;
        }
        //If we're deleting the head node
        if(n == length){
         return head = head.next;
        
        }
        //IF WE ARE DELETING ANYTHING OTHER THAN THE HEAD
        Node prev = head;
        for(int i = 1;i<length-n;i++){ //length - n means node before the node we need to remove
            prev = prev.next;
        }
        //skip the target node
        if(prev.next!= null){
            prev.next = prev.next.next;
        }
        return head;

    }
    // to print
    public static void Printlist(Node head){
        Node curr = head;
        while(curr != null){
            System.out.println(curr.data + "->");
            curr = curr.next;
        }
        System.out.println("null");
    }
    //main method
    public static void main(String[] args){
        //creating the list
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);
        System.out.println("list");
        Printlist(head);
    int n = 3;
    head = RemoveNthNODE(head,n);
    System.out.println("AFTER REMOVING NTH NODE" );
    Printlist(head);
    }
}
