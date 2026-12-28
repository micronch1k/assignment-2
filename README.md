# Assignment 2 | Java data structures

Run with JDK 17 or newer from the repository root.

```sh
javac *.java
java Main
```

Main runs the same tests on both lists, checks stack and queue order, and drains a heap containing duplicate priorities. A successful run prints `All tests passed`.

- MyArrayList doubles its capacity when full. Indexed access takes O(1) time.
- MyLinkedList uses a doubly linked chain and walks from the nearer end.
- MyStack uses the array tail for amortized O(1) pushes and O(1) pops.
- MyQueue appends at the linked tail and removes from the head in O(1).
- MyMinHeap uses array indices to find parents and children. Minimum lookup takes O(1). Insertion takes amortized O(log n) and extraction takes O(log n).

Students sort by ascending ID. List searches compare both ID and name. Both lists use stable insertion sort with O(n²) worst-case time and O(n) auxiliary space. Null students are rejected. Empty removals and reads throw IndexOutOfBoundsException. Call hasNext before next because exhausted iterators throw IllegalStateException under the assignment's java.util restriction.

