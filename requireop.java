
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class Stack {
    Node top;
    int count = 0;

    // 1. Push operation
    void push(int data) {
        Node newNode = new Node(data);

        newNode.next = top;
        top = newNode;

        count++;
        System.out.println(data + " pushed into stack");
    }

    // 2. Pop operation
    int pop() {
        if (top == null) {
            System.out.println("Stack Underflow");
            return -1;
        }

        int removed = top.data;
        top = top.next;

        count--;
        return removed;
    }

    // 3. Peek operation
    int peek() {
        if (top == null) {
            System.out.println("Stack is empty");
            return -1;
        }

        return top.data;
    }

    // 4. isEmpty operation
    boolean isEmpty() {
        return top == null;
    }

    // 5. Size operation
    int size() {
        return count;
    }

    // 6. Display operation
    void display() {
        if (top == null) {
            System.out.println("Stack is empty");
            return;
        }

        Node temp = top;

        System.out.println("Stack elements:");

        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
}

public class requireop {
    public static void main(String[] args) {

        Stack s = new Stack();

        s.push(10);
        s.push(20);
        s.push(30);

        s.display();

        System.out.println("Top element: " + s.peek());

        System.out.println("Removed element: " + s.pop());

        System.out.println("Stack size: " + s.size());

        System.out.println("Is stack empty? " + s.isEmpty());

        s.display();
    }
}
