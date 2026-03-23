package Day11;

class Node1 {
    int data;
    Node1 next;

    Node1(int data) {
        this.data = data;
        next = null;
    }
}

public class josephusproblem {
    static Node1 head = null;

    public void circularll(int n) {
        if (n <= 0) return;
        head = new Node1(1);
        Node1 temp = head;
        for (int i = 2; i <= n; i++) {
            temp.next = new Node1(i);
            temp = temp.next;
        }
        temp.next = head; // make it circular
    }

    void display(int n) {
        Node1 temp = head;
        int count = 0;
        while (temp != null && count < n) {
            System.out.print(temp.data + " -> ");
            temp = temp.next; // ✅ Fix: advance pointer
            count++;
        }
        System.out.println("back to head");
    }

    public static void main(String[] args) {
        josephusproblem cll = new josephusproblem();
        cll.circularll(7);   // ✅ Fix: removed circularll() with no args
        cll.display(7);
    }
}