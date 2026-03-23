package Day11;

class Node2 {
    int data;
    Node2 next;
    Node2(int data) {
        this.data = data;
        next = null;
    }
}

public class JosephusProblem1 {
    static Node2 head = null;

    public void circularLL(int n) {
        if (n <= 0) return;
        head = new Node2(1);
        Node2 temp = head;
        for (int i = 2; i <= n; i++) {
            temp.next = new Node2(i);
            temp = temp.next;
        }
        temp.next = head; // make it circular list
    }

    public int josephus(int k) {
        System.out.println();
        if (head == null || head.next == null) return -1;
        Node2 prev = null;
        Node2 curr = head;
        while (curr.next != curr) {
            for (int i = 1; i < k; i++) {
                prev = curr;
                curr = curr.next;
            }
            System.out.println("Eliminated: " + curr.data);
            prev.next = curr.next;
            curr = prev.next; // handing over the gun to next after shooting
        }
        head = curr;
        return curr.data;
    }

    void display(int n) {
        Node2 temp = head;
        int count = 0;
        while (temp != null && count < n) {
            System.out.print(temp.data + " ->");
            temp = temp.next;
            count++;
        }
        System.out.print("Back to head");
    }

    public static void main(String[] args) {
        JosephusProblem1 cll = new JosephusProblem1();
        cll.circularLL(7);
        cll.display(7);
        int survivor = cll.josephus(2);
        System.out.println("Thala for a Reason: " + survivor);
    }
}