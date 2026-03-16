class Node {
    char data;
    Node next;

    Node(char data) {
        this.data = data;
        this.next = null;
    }
}

public class Main {

    static Node reverse(Node head) {
        Node prev = null;
        Node current = head;

        while(current != null) {
            Node next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        return prev;
    }

    public static void main(String[] args) {

        String word = "madam";

        Node head = null;
        Node tail = null;

        for(int i = 0; i < word.length(); i++) {
            Node newNode = new Node(word.charAt(i));

            if(head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        Node reversedHead = reverse(head);

        Node temp1 = head;
        Node temp2 = reversedHead;

        boolean isPalindrome = true;

        while(temp1 != null && temp2 != null) {
            if(temp1.data != temp2.data) {
                isPalindrome = false;
                break;
            }
            temp1 = temp1.next;
            temp2 = temp2.next;
        }

        if(isPalindrome) {
            System.out.println(word + " is a Palindrome");
        } else {
            System.out.println(word + " is NOT a Palindrome");
        }
    }
}