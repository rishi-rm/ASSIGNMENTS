import java.util.HashSet;
import java.util.Set;

public class Question5 {
    private static class Node {
        int data;
        Node next;
        Node(int value) {
            data = value;
        }
    }

    public static void main(String[] args) {
        Node first = new Node(1);
        Node second = new Node(2);
        Node third = new Node(3);
        Node fourth = new Node(4);
        first.next = second;
        second.next = third;
        third.next = fourth;
        fourth.next = second;

        Set<Node> seen = new HashSet<>();
        Node temp = first;
        while (temp != null) {
            if (!seen.add(temp)) {
                System.out.print("true");
                return;
            }
            temp = temp.next;
        }
        System.out.print("false");
    }
}
