                Iterable
                   │
              Collection
       ┌──────────┼───────────┐
      List       Set        Queue
       │          │            │
  ArrayList   HashSet       PriorityQueue
  LinkedList  TreeSet       Deque, etc.
  Vector



Common Interfaces
1. List (ordered, duplicates allowed)

Preserves insertion order.

Allows duplicate elements.

👉 Implementations:

ArrayList → Dynamic array.

LinkedList → Doubly linked list.

Vector → Synchronized version of ArrayList.

Stack → LIFO structure (extends Vector).

2. Set (unordered, unique elements only)

No duplicates allowed.

Order is not guaranteed.

👉 Implementations:

HashSet → Fast, no order guarantee.

LinkedHashSet → Maintains insertion order.

TreeSet → Sorted set (ascending order by default).

3. Queue (FIFO – First In First Out)

Used for scheduling tasks, order processing.

Head = first element, Tail = last element.

👉 Implementations:

PriorityQueue → Elements ordered by priority.

ArrayDeque → Double-ended queue (can act like stack/queue).

4. Map (Key–Value pairs)

Each key is unique, values can be duplicated.

👉 Implementations:

HashMap → Fast, no order.

LinkedHashMap → Preserves insertion order.

TreeMap → Sorted by keys.

Hashtable → Thread-safe.


Scenario: Online Food Delivery App (like Zomato/Swiggy)

You are building a food ordering system.

A user can add items to the cart (Pizza, Burger, Drinks, etc.).

A user can remove items if they change their mind.

A user can update the quantity of a specific item.

At any point, you need to show the entire cart.

Finally, you calculate the total bill.

Here, ArrayList is perfect because:

The number of items is dynamic (cart size can grow/shrink).

We need fast access by index.

We want to iterate over the items easily.