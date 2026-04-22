package Modul7;

public class CustomStack {
    Node top;
    int size = 0;

    public void push(int x) {
        Node n = new Node(x);
        n.next = top;
        top = n;
        size++;
    }

    public int pop() {
        if (top == null) {
            throw new RuntimeException("Stack is empty");
        }
        int val = top.data;
        top = top.next;
        size--;
        return val;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int peek() {
        if (top == null) {
            throw new RuntimeException("Stack is empty.");
        }
        return top.data;
    }

    public void push2(int x, int position) {
        int positionUbah = size - position;

        Node m = top;
        for (int i = 0; i < positionUbah - 1; i++) {
            m = m.next;
        }

        Node nodeBaru = new Node(x);
        nodeBaru.next = m.next;
        m.next = nodeBaru;
        size++;
    }


    public static void main(String[] args) {
        CustomStack custom = new CustomStack();
        custom.push(1);
        custom.push(2);
        custom.push(3);
        custom.push(4);

        System.out.print("Data paling atas: ");
        System.out.println("[" + custom.peek() + "]");

        custom.push2(5, 1);

        System.out.print("Custom Stack: ");
        while (!custom.isEmpty()) {
            System.out.print("[" + custom.pop() + "]");
        }
        System.out.println("End.");
    }
}
