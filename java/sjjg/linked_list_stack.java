class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class Stack { // 类名应该为 Stack
    private Node top;

    public Stack() {
        this.top = null;
    }

    public void push(int value) {
        Node newNode = new Node(value);
        if (top == null) {
            top = newNode;
        } else {
            newNode.next = top;
            top = newNode;
        }
        System.out.println(value + " pushed to stack");
    }

    public void pop() {
        if (top == null) {
            System.out.println("Stack underflow");
        } else {
            int poppedValue = top.data;
            top = top.next;
            System.out.println(poppedValue + " popped from stack");
        }
    }

    public void display() {
        if (top == null) {
            System.out.println("Stack is empty");
        } else {
            System.out.println("Elements in the stack: ");
            Node current = top;
            while (current != null) {
                System.out.println(current.data);
                current = current.next;
            }
        }
    }
}

public class linked_list_stack { // 类名应该为 linked_list_stack
    public static void main(String[] args) {
        Stack stack = new Stack(); // 使用正确的类名

        stack.push(10);
        stack.push(20);
        stack.push(30);

        stack.display();

        stack.pop();
        stack.pop();

        stack.display();
    }
}