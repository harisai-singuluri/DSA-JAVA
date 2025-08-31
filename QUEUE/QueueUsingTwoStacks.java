package QUEUE;
import java.util.*;

public class QueueUsingTwoStacks {
    Stack<Integer> stack1;
    Stack<Integer> stack2;

    public QueueUsingTwoStacks() {
        stack1 = new Stack<>();
        stack2 = new Stack<>();
    }

    public void enqueue(int x) {
        stack1.push(x);
    }

    public int dequeue() {
        if (stack1.isEmpty() && stack2.isEmpty()) {
            System.out.println("EMPTY");
            return -1;
        }

        if (stack2.isEmpty()) {
            while (!stack1.isEmpty()) {
                stack2.push(stack1.pop());
            }
        }

        return stack2.pop();
    }

    public int peek() {
        if (stack1.isEmpty() && stack2.isEmpty()) {
            System.out.println("EMPTY");
            return -1;
        }

        if (stack2.isEmpty()) {
            while (!stack1.isEmpty()) {
                stack2.push(stack1.pop());
            }
        }

        return stack2.peek();
    }

    public boolean isEmpty() {
        return stack1.isEmpty() && stack2.isEmpty();
    }

    // ✅ main method MUST be inside the class
    public static void main(String[] args) {
        QueueUsingTwoStacks q = new QueueUsingTwoStacks();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        System.out.println("Dequeued: " + q.dequeue());  // 10
        System.out.println("Front: " + q.peek());         // 20
        System.out.println("Dequeued: " + q.dequeue());  // 20
        System.out.println("Is Empty? " + q.isEmpty());  // false
        System.out.println("Dequeued: " + q.dequeue());  // 30
        System.out.println("Is Empty? " + q.isEmpty());  // true
    }
}
