```java
import java.util.Scanner;

public class WEEK12_Q3 {

    // STACK implementation
    static class Stack {

        String[] pile = new String[3];
        int top = -1;

        void push(String book) {

            if (top == 2) {
                System.out.println(book + " rejected: pile is full");
                return;
            }

            pile[++top] = book;

            System.out.println(book + " placed on pile");
        }

        void pop() {

            if (top == -1) {
                System.out.println("pile is empty");
                return;
            }

            System.out.println("shelved " + pile[top]);

            pile[top] = null;
            top--;
        }
    }

    // QUEUE implementation
    static class Queue {

        String[] line = new String[3];

        int front = 0;
        int rear = -1;
        int count = 0;

        void enqueue(String student) {

            if (count == 3) {
                System.out.println(student + " rejected: line is full");
                return;
            }

            rear = (rear + 1) % 3;

            line[rear] = student;
            count++;

            System.out.println(student + " joined the line");
        }

        void dequeue() {

            if (count == 0) {
                System.out.println("no one waiting");
                return;
            }

            System.out.println("served " + line[front]);

            line[front] = null;

            front = (front + 1) % 3;

            count--;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Stack stack = new Stack();
        Queue queue = new Queue();

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            String command = sc.next();

            switch (command) {

                case "RETURN":

                    String book = sc.next();
                    stack.push(book);
                    break;

                case "SHELVE":

                    stack.pop();
                    break;

                case "WAIT":

                    String student = sc.next();
                    queue.enqueue(student);
                    break;

                case "SERVE":

                    queue.dequeue();
                    break;
            }
        }

        sc.close();
    }
}
```