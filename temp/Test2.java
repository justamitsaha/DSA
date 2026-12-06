package temp;

public class Test2 {
    public static void main(String[] args) {
            ListNode head = new ListNode();
            ListNode l1 = head;
            for (int i = 0; i < 5; i++) {
                l1.next = new ListNode(i);
                l1 = l1.next;
            }

            System.out.println(head.next);
    }

    static class ListNode {
        public int val;
        public ListNode next;

        public ListNode() {
        }

        public ListNode(int val) {
            this.val = val;
        }

        public ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }

        /**
         * Helper to create a linked list from an array of integers.
         */
        public static ListNode of(int... values) {
            if (values == null || values.length == 0)
                return null;
            ListNode dummy = new ListNode(0);
            ListNode curr = dummy;
            for (int v : values) {
                curr.next = new ListNode(v);
                curr = curr.next;
            }
            return dummy.next;
        }

        /**
         * Helper to print the linked list in readable format: [1 -> 2 -> 3]
         */
        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            ListNode curr = this;
            while (curr != null) {
                sb.append(curr.val);
                if (curr.next != null)
                    sb.append(" -> ");
                curr = curr.next;
            }
            sb.append("]");
            return sb.toString();
        }
    }
}
