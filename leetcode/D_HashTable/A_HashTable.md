## **Hash Table (Hash Map / Dictionary)**

- Also known as:
  - **Hash Map** or **Dictionary** in other languages.
- An important data structure to understand:
  - Internal implementation.
  - Usage in languages like Java, Python, C++, C#, and JavaScript.

### **What Is a Hash Table?**

- A hash table is an **associative data structure**.
- It associates a **key** with a **value**.
- Stores data as key-value pairs.

**Example: Vehicle sales**

| Key (Manufacturer) | Value (Sales in millions) |
| ------------------ | ------------------------- |
| Toyota             | 4.5                       |
| Volkswagen Group   | 3.0                       |
| Honda              | 2.2                       |

### **Fundamental Operations**

- `put(key, value)`: Inserts a key-value pair or updates the value associated with an existing key.
- `get(key)`: Retrieves the value associated with a key.
- If the key does not exist, returns `null` or an empty object, depending on the language.

```
ht.put("Toyota", 7);

ht.get("Toyota"); // 7
```

- Hash tables provide `get` and `put` operations in **almost O(1)** time.
- The word *almost* is important; the reason it is not exactly O(1) will be covered when discussing internal implementation.

### **Hash Table as a Generalized Array**

- An array also associates a key with a value:
  ```
  r[0] = 7;
  ```
  - Key: Integer index (`0`)
  - Value: `7`
- Array indices must be integers (`0, 1, 2, ...`).
- A hash table generalizes this concept by allowing different types of keys and values.

```
ht["Toyota"] = 7;
```

- Keys can be strings, objects, doubles, etc., as long as the key type is **hashable**.
- Values can be of different data types.

### **Key Takeaway**

\- A hash table stores key-value pairs and provides fast retrieval and updates using keys.


## **Internal Working of a Hash Table**

\- A hash table internally uses:

- An **array**.
- A **hash function** to map keys to array indices.

### **Hash Function**

\- Takes a key as input and produces a numeric hash value.

- Example: `hash("Toyota") = 79`

**Properties of a hash function:**

1\. **Pure function (stateless):**

- Output depends only on the input.
- The same key always produces the same hash value.
- Example: `hash("Toyota")` always returns `79`, regardless of how many times it is called.

2\. **Low collision probability:**

- Different keys are unlikely to produce the same hash value.
- Example:
  - `hash("Toyota") = 79`
  - `hash("Tesla") = 1034`
- The probability is very low, but not zero.

### **How a Hash Table Stores a Key-Value Pair**

- Assume the internal array has size `n = 7`.
- To execute `ht.put("Toyota", 7)`:

1. Compute the hash value:
   - `hash("Toyota") = 79`
2. Calculate the array index using modulo:
   - `index = hash % n`
   - `79 % 7 = 2`
3. Store the value `7` at array index `2`.

Example: Toyota → Hash value 79 → Index 2

\- Another example: `ht.put("Tesla", 1)`

- `hash("Tesla") = 1034`
- `1034 % 7 = 5`
- Store `1` at index `5`.

### **How a Hash Table Retrieves a Value**

\- To execute `ht.get("Toyota")`:

1. Compute the hash value again:
   - `hash("Toyota") = 79`
2. Calculate the index:
   - `79 % 7 = 2`
3. Retrieve the value at index `2`.
   - Result: `7`

### **Overall Working**

- The hash table maps a key (which need not be an integer) to an array index (an integer).
- The hash function ensures the same key produces the same hash value during both insertion and retrieval.
- The modulo operation maps the hash value to a valid array index.

**Next:** Understanding collisions in hash tables and how to resolve them.

## **Collision Handling in Hash Tables**

### **What Is a Collision?**

- A **collision** occurs when two different keys get mapped to the same array index.
- Collisions can happen because:
  - Two keys produce the same hash value (less common).
  - Different hash values produce the same index after applying modulo.
- As the number of keys increases relative to the array size, the probability of collisions increases.
- More collisions can reduce hash table performance.

### **Example**

Assume the hash table has an array of size `7`.

| Key    | Hash Value | Index (`hash % 7`) |
| ------ | ---------- | ------------------ |
| Toyota | 79         | 2                  |
| Tesla  | 1034       | 5                  |
| VW     | 51         | 2                  |

- Toyota and VW both map to index `2`.
- Since index `2` is already occupied, a collision occurs.

### **Collision Resolution: Chaining**

- **Chaining** is one of the easiest and most common collision-resolution techniques.
- Instead of storing a single key-value pair at an index, store a **linked list**.
- Each linked-list node contains a key-value pair.

Example at index `2`:

```
Index 2
   |
   v
[ VW, 3 ] -> [ Toyota, 7 ] -> null
```

- When another key maps to the same index, add its node to the linked list.
- Multiple elements can be stored at the same index.

### **Retrieving a Value with Chaining**

Example: `ht.get("Toyota")`

1. Compute the hash value: `79`.
2. Calculate the index: `79 % 7 = 2`.
3. Access the linked list at index `2`.
4. Search the list for the key `"Toyota"`.
5. Return its associated value (`7`).

### **Time Complexity**

| Case         | Complexity | Reason                                                                    |
| ------------ | ---------- | ------------------------------------------------------------------------- |
| Best case    | O(1)       | No collisions; direct access                                              |
| Average case | O(1)       | A good hash function distributes keys across slots                        |
| Worst case   | O(n)       | All keys collide into one slot; the entire linked list may need searching |

- In the worst case, all `n` keys can map to the same index.
- Searching for a key may require traversing the entire linked list.

### **Amortized O(1)**

- Hash table insertion and retrieval are generally considered **amortized O(1)**.
- Most operations take O(1), but a few operations may take O(n) due to collisions.
- When averaged across operations, the overall complexity remains closer to O(1).
- This explains why hash table operations are described as **almost O(1)** rather than exactly O(1).


## **Types of Hash Tables**

There are two main types of hash tables commonly available across languages like Java, C++, and Python.

### **1. Unordered Hash Table (Unordered Hash Map)**

- Uses an **array internally**.
- This is the implementation discussed in the previous sections.
- Time complexity:

| Case         | Time Complexity |
| ------------ | --------------- |
| Average case | O(1) amortized  |
| Worst case   | O(n)            |

- Worst-case O(n) can occur when many or all keys collide into the same slot.
- This is rare in practical scenarios with a good hash function.
- The unordered hash table is the most frequently used variation.

### **2. Ordered Hash Table (Ordered Hash Map)**

- Uses a **balanced binary search tree internally**.
- Time complexity:

| Case         | Time Complexity |
| ------------ | --------------- |
| Average case | O(log n)        |
| Worst case   | O(log n)        |

### **Comparison**

| Aspect             | Unordered Hash Table | Ordered Hash Table |
| ------------------ | -------------------- | ------------------ |
| Internal structure | Array                | Balanced BST       |
| Average time       | O(1) amortized       | O(log n)           |
| Worst-case time    | O(n)                 | O(log n)           |
| Performance        | Faster on average    | More predictable   |

### **Trade-off**

\- **Unordered Hash Table:**

- Very low average-case complexity.
- Higher worst-case complexity (O(n)).

\- **Ordered Hash Table:**

- Higher average-case complexity (O(log n)).
- Lower and predictable worst-case complexity (O(log n)).

\- Choose based on the situation:

- Prefer unordered when average-case performance is important.
- Prefer ordered when you want to avoid the possibility of O(n) worst-case performance.

\- Most languages provide both ordered and unordered variations of hash tables. Subsequent sections cover their language-specific implementations.


## **Using Hash Tables in Java**

Java provides built-in classes to use hash tables without implementing them manually.

### **1. Three Important Entities**

`Map`

- An interface in Java.
- Defines methods to associate keys with values.

`HashMap`

- A class that implements the `Map` interface.
- Internally uses an unordered hash table.
- Average `get()` and `put()` complexity: **O(1) amortized**.

`TreeMap`

- A class that implements the `Map` interface.
- Internally uses a balanced binary search tree.
- `get()` and `put()` complexity: **O(log n)**.

Both HashMap and TreeMap implement the same Map interface. Their internal implementations differ, but their basic usage remains the same.

### **2. Creating a Map**

Example: Map a `String` key to an `Integer` value.

```
Map<String, Integer> map = new HashMap<>();
```

To use TreeMap instead:

```
Map<String, Integer> map = new TreeMap<>();
```

### **3. Basic Map Operations**

`put(key, value)`**&#x20;— Insert or update**

```
map.put("banana", 10);
map.put("apple", 12);
map.put("tomato", 8);
```

`get(key)`**&#x20;— Retrieve value**

```
map.get("tomato"); // 8
map.get("apple");  // 12
```

`containsKey(key)`**&#x20;— Check whether key exists**

```
map.containsKey("banana"); // true
map.containsKey("potato"); // false
```

\- If a key does not exist, `get()` returns `null`.

### **4. Iterating Over Keys**

\- `keySet()` returns a `Set` containing all keys.

```
Set<String> keys = map.keySet();

for (String key : keys) {
    System.out.println(key);
}
```

\- Shorter version:

```
for (String key : map.keySet()) {
    System.out.println(key);
}
```

- `HashMap` does not guarantee any particular iteration order.
- The order may differ from the insertion order.

### **5. Iterating Over Values**

\- `values()` returns a collection of all values.

```
for (Integer value : map.values()) {
    System.out.println(value);
}
```

### **6. Other Important Methods**

`size()`

\- Returns the number of key-value pairs.

```
map.size(); // 3
```

`remove(key)`

\- Removes the entry associated with the specified key.

```
map.remove("tomato");
map.size(); // 2
```

### **7. HashMap vs TreeMap: Ordering**

| Feature            | HashMap             | TreeMap          |
| ------------------ | ------------------- | ---------------- |
| Internal structure | Hash table          | Balanced BST     |
| Ordering           | No guaranteed order | Sorted order     |
| Default ordering   | None                | Natural ordering |
| `get()` / `put()`  | O(1) amortized      | O(log n)         |

- `TreeMap` maintains keys in sorted order by default.
- For strings, it uses natural lexicographical (lexicographic) ordering.

Example:

Insertion order:

```
banana, apple, tomato
```

TreeMap iteration order:

```
apple, banana, tomato
```

\- A custom `Comparator` can be provided to TreeMap to define a different key ordering.

### **8. Which One Should You Use?**

- **HashMap** is preferred for most applications because it is more efficient on average.
- Use **TreeMap** when sorted key ordering is specifically required.
- Both provide the same basic Map operations; only their internal implementation and ordering behavior differ.

### **Main Methods to Remember**

| Method             | Purpose               |
| ------------------ | --------------------- |
| `put(key, value)`  | Insert or update      |
| `get(key)`         | Retrieve value        |
| `containsKey(key)` | Check key existence   |
| `keySet()`         | Get all keys          |
| `values()`         | Get all values        |
| `size()`           | Get number of entries |
| `remove(key)`      | Remove an entry       |