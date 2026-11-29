package temp;

public class Test {

    public static void main(String[] args) {
        createList(9);
    }

    public static void createList(int n){
        ListNode head = new ListNode();
        ListNode current = head;
        for (int i = 0; i < n; i++) {
            ListNode reference = new ListNode(i);
            current.next = reference;
            current = current.next;
        }

        System.out.println(head.next);
    }


    static class ListNode {
        public int val;
        public ListNode next;

        public ListNode(){
        }

        // Adding a constructor eliminates repetitive value assignment
        public ListNode(int val) {
            this.val = val;
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder("[");
            ListNode curr = this;
            while (curr != null) {
                sb.append(curr.val);
                if (curr.next != null) {
                    sb.append(" -> ");
                }
                curr = curr.next;
            }
            return sb.append("]").toString();
        }
    }
}