package temp;

public class Test {

    public static void main(String[] args) {
        Test solver = new Test();

        // Scenario 1: Standard removal from middle [1 -> 2 -> 3 -> 4 -> 5], n = 2 -> [1 -> 2 -> 3 -> 5]
        ListNode l1 = ListNode.of(1, 2, 3, 4, 5);
        System.out.println("Scenario 1: Original: " + l1);
        System.out.println("  Remove 2nd from end: " + solver.removeNthFromEnd(l1, 2));
        System.out.println("  Expected:           [1 -> 2 -> 3 -> 5]\n");

        // Scenario 2: Single node list, n = 1 -> null
        ListNode l2 = ListNode.of(1);
        System.out.println("Scenario 2 - Single node: " + l2);
        System.out.println("  Remove 1st from end:    " + solver.removeNthFromEnd(l2, 1));
        System.out.println("  Expected:              null\n");

        // Scenario 3: Remove the head node [1 -> 2], n = 2 -> [2]
        ListNode l3 = ListNode.of(1, 2);
        System.out.println("Scenario 3 - Remove Head: " + l3);
        System.out.println("  Remove 2nd from end:    " + solver.removeNthFromEnd(l3, 2));
        System.out.println("  Expected:              [2]");
    }

    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0, head);
        ListNode fast = dummy;
        ListNode slow = dummy;

        // Advance fast by n + 1 steps to establish the gap
        // for (int i = 0; i <= n; i++) {
        //     fast = fast.next;
        // }

        // Walk both until fast reaches null
        // while (fast != null) {
        //     slow = slow.next;
        //     fast = fast.next;
        // }

        //Can do this also instead of moving to n+ 1 steps checking for fast.next != null
        //we can move fast n steps and check for fast.next is null.
        for (int i = 0; i < n; i++) {
            fast = fast.next;
        }
        
        // Walk both until fast reaches null
        while (fast.next != null) {
            slow = slow.next;
            fast = fast.next;
        }



        // Remove the target node
        slow.next = slow.next.next;

        return dummy.next;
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