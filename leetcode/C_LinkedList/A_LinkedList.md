## Issues with arrays

1. Have fixed space
2. Inserting in the middle is expensive
3. Deleting is expensive

## Linked List

- Lined list is a type of list in which the elements are linked together, like in a chain.
- Linked list is not contiguous i.e. elements are not placed contiguously in memory
- Each element/ node has 2 item data and reference to next node
- Like array, we can't access elements contiguously so it takes more time 0(n)
- But inserting and deleting is quick as we just have to change the reference 

## Custom Linked list implementation

Look at the `createList` function. We are holding the rerferenence of the starting point usng `head` and then then the chanin is created using `current`which stores the value in `next` and then shifts its reference to `next`.

```java
public class Test {

    public static void main(String[] args) {
        ListNode head = createList(3);
        System.out.println(head);
    }

    public static ListNode createList(int n) {
        ListNode head = new ListNode(); // Temporary anchor node
        ListNode current = head;

        for (int i = 0; i < n; i++) {
            current.next = new ListNode(i);
            current = current.next;
        }

        return head.next; // The real head is right after dummy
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
```

## Double linked List

- Each node has reference to back and front
- More benefit as in single linked list we only trave forward in double linked list we can travel forward and backward
- So all the practical implementations of linked lists that you will see in any language, whether it is Java, C++ C#, it will always be doubly linked list, because doubly linked list is much better compared to singly linked list. And it's uh, and the memory that they take is also pretty similar.

## Problems

### 1.what will this print?
```java
public class Test {
    public static void main(String[] args) {
        LinkedList<Integer> integers = new LinkedList<>();
        integers.add(10);
        integers.add(20);
        integers.add(30);
        integers.add(2, 40);
        integers.add(1,35);
        System.out.println(integers);

        ArrayList<Integer> integers1 = new ArrayList<>();
        integers1.add(10);
        integers1.add(20);
        integers1.add(30);
        integers1.add(2, 40);
        integers1.add(1,35);
        System.out.println(integers1);
    }
}
```