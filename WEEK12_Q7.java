import java.util.Scanner;

public class WEEK12_Q7 {

    // Node class
    static class Node {
        String data;
        Node next;

        Node(String data) {
            this.data = data;
            this.next = null;
        }
    }

    // Build linked list
    static Node build(String[] stops) {
        Node head = null;
        Node tail = null;

        for (int i = 0; i < stops.length; i++) {
            Node newNode = new Node(stops[i]);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        return head;
    }

    // Print route
    static void printRoute(Node head) {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        String[] stops = new String[n];

        for (int i = 0; i < n; i++) {
            stops[i] = sc.next();
        }

        Node head = build(stops);

        printRoute(head);

        int count = 0;
        String first = head.data;
        String last = "";

        Node temp = head;

        while (temp != null) {
            count++;
            last = temp.data;
            temp = temp.next;
        }

        System.out.println("Stops: " + count + ", First: " + first + ", Last: " + last);

        sc.close();
    }
}