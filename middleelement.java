public class middleelement {
     static int findMiddle(Stack s) {
        if (s.top == null) {
            return -1;
        }

        Node slow = s.top;
        Node fast = s.top;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow.data;
    }
}
