package STACK;
import java.util.*;
public class ReverseStack {
    public static void InsertAtBottom(Stack<Integer> S,int data){
        if(S.isEmpty()){
            System.out.println("empty stack");
            S.push(data);
            return;
        }
       int top = S.pop();
       InsertAtBottom(S,data);//recursive call-- runs untill stack becomes empty\
       S.push(top); //it runs after the completion of recurison fun only,it means that untill stack becomes empty it wont come to thsi line
    }
    public static void Reverse(Stack<Integer> stack){
        if(stack.isEmpty()){
            System.out.println("empty stack u can insert at bottom");
            return;
        }
        int top = stack.pop();
        System.out.println("reverseStack: Popped " + top);
        Reverse(stack); // recursively revesre the rest;
        System.out.println("reverseStack: Inserting " + top + " at bottom");
        InsertAtBottom(stack,top);
        System.out.println("reverseStack: Stack after inserting " + top + " → " + stack);
    }
    public static void main(String[] args){
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);

        System.out.println("Original Stack (top → bottom): " + stack);

        Reverse(stack);
        System.out.println("Reversed Stack (top → bottom): " + stack);

    }
    }
