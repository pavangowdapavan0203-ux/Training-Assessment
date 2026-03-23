class Node {
    int data;
    Node next;
    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class addfirst {
    static Node head = null;

    public void addFirst(int data) {
        Node newNode1 = new Node(data);  // ✅ was newNode
        newNode1.next = head;
        head = newNode1;                 // ✅ was missing update
    }

    public void addLast(int data) {
        Node newNode1 = new Node(data);
        if (head == null) {
            head = newNode1;             // ✅ was newNode
            return;
        }
        Node curr = head;
        while (curr.next != null) {
            curr = curr.next;
        }
        curr.next = newNode1;            // ✅ was newNode
    }

    public void addposition(int data, int position) {
        Node newNode1 = new Node(data);  // ✅ was newNode
        if (position == 1) {
            addFirst(data);
            return;
        }
        Node curr = head;
        for (int i = 1; i < position - 1 && curr != null; i++) {
            curr = curr.next;
        }
        if (curr == null) {
            System.out.println("Position out of bounds");
            return;
        }
        newNode1.next = curr.next;       // ✅ was newNode
        curr.next = newNode1;            // ✅ was newNode
    }

    public void display() {
        Node curr = head;
        while (curr != null) {
            System.out.print(curr.data + " ->");
            curr = curr.next;
        }
        System.out.println("null");
        System.out.println();
    }

    public static void main(String[] args) {
        addfirst list = new addfirst();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.addLast(40);
        list.addLast(50);
        list.addFirst(60);
        list.display();
        list.addposition(70, 5);
        list.display();
    }
}