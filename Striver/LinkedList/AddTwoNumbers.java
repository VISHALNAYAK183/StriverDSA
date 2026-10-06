class Node {

    int data;
    Node next;

    Node(int data1) {
        this.data = data1;
        this.next = null;
    }
}


class Conversion {

    Node convert2LL(int[] arr) {

        if (arr.length == 0) {
            return null;
        }

        Node head = new Node(arr[0]);
        Node prev = head;

        for (int i = 1; i < arr.length; i++) {

            Node temp = new Node(arr[i]);

            prev.next = temp;
            prev = temp;
        }

        return head;
    }
}


public class AddTwoNumbers {

    static Node addTwoNumbers(Node head1, Node head2) {

        // Write your logic here using a dummy node
        // I solved this in Leet Code check there

        return null;
    }


    private static void print(Node head) {

        while (head != null) {
            System.out.print(head.data + " ");
            head = head.next;
        }

        System.out.println();
    }


    public static void main(String[] args) {

        int[] arr1 = {2, 4, 3};
        int[] arr2 = {5, 6, 4};

        Conversion con = new Conversion();

        Node head1 = con.convert2LL(arr1);
        Node head2 = con.convert2LL(arr2);

        System.out.print("Number 1: ");
        print(head1);

        System.out.print("Number 2: ");
        print(head2);

        Node result = addTwoNumbers(head1, head2);

        System.out.print("Result:   ");
        print(result);
    }
}