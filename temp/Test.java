package temp;

public class Test {

    public static void main(String[] args) {
        Test solver = new Test();

        // Scenario 1: Standard 5-node list [1 -> 2 -> 3 -> 4 -> 5]
        ListNode l1 = ListNode.of(1, 2, 3, 4);
        System.out.println("Scenario 1 - Iterative:");
        System.out.println("  Original: " + l1);
        System.out.println("  Reversed: " + solver.reverseList(l1));
        System.out.println("  Expected: [5 -> 4 -> 3 -> 2 -> 1]\n");

        // Scenario 2: Two-node list using recursive approach [1 -> 2]
        // ListNode l2 = ListNode.of(1, 2);
        // System.out.println("Scenario 2 - Recursive:");
        // System.out.println(" Original: " + l2);
        // System.out.println(" Reversed: " + solver.reverseListRecursive(l2));
        // System.out.println(" Expected: [2 -> 1]\n");

        // // Scenario 3: Empty list
        // System.out.println("Scenario 3 - Empty list: " +
        // solver.reverseListRecursive(null) + " | Expected: null");
    }

    public ListNode reverseList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        System.out.println("Head: " + head);
        ListNode result = reverseList(head.next);
        System.out.println("Updated head: " + head);
        head.next.next = head; // Point the next node's next back to head
        head.next = null;      // Cut old forward pointer

        return result;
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