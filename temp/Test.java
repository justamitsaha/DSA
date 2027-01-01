package temp;

import java.util.HashMap;

public class Test {

    public static void main(String[] args) {
        System.out.println(11/2);
        HashMap<String, String> map = new HashMap<>();
        System.out.println(map.put("abc", "abc"));
        System.out.println(map.put("abc", "abc"));
        System.out.println(map.putIfAbsent("abe", "abe"));
        System.out.println(map.putIfAbsent("abe", "abe"));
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