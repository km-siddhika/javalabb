
import java.util.Scanner;

class Node {
    int data;
    Node prev;
    Node next;

    Node(int data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

public class q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

       
        for (int i = 0; i < n; i++) {
            int value = sc.nextInt();

            Node newNode = new Node(value);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        Node current = head;
        Node temp = null;

        while (current != null) {

        
            temp = current.prev;
            current.prev = current.next;
            current.next = temp;

           
            current = current.prev;
        }

       
        temp = head;
        head = tail;
        tail = temp;

       
        current = head;

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }

        System.out.println();

       
        current = tail;

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.prev;
        }

        sc.close();
    }
}
