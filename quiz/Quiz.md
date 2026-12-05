1. What will this print?

```java
public class Test2 {
    public static void main(String[] args) {
        System.out.println("result" +recursion(4));
    }

    public static int recursion(int i) {
        System.out.println(i);
        int count = 0;
        i--;
        if (i > 0)
            count = count + recursion(i);

        return count;
    }
}
```