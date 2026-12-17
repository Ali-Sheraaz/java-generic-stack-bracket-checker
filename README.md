# Generic Stack & Bracket-Balance Checker (`Stack<A>`)

A custom, generic **Last-In, First-Out (LIFO)** stack implementation in Java backed by a singly linked list (`Node<A>`), paired with an `O(n)` syntax delimiter validator (`bracketCheck`).

## Implementation Highlights
* **Singly Linked List Backing (`Node<A>`):** Dynamically allocates nodes on `push`, avoiding fixed-capacity limits or costly array-resizing spikes.
* **Constant-Time Core Operations:** `push`, `pop`, `top`, `size`, and `isEmpty` all operate directly on the `topNode` reference and `stackSize` counter in **O(1)** time.
* **Defensive Error Handling:** Throws `java.util.EmptyStackException` when `pop()` or `top()` is invoked on an empty stack.
* **Bracket-Balance Application (`bracketCheck`):** Validates nested `( )`, `[ ]`, and `{ }` delimiters in a single left-to-right pass while ignoring non-bracket characters.

## Time & Space Complexity (Big-O Analysis)

| Method | Best Case | Average Case | Worst Case | Space Complexity | Why |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **`push(A data)`** | **O(1)** | **O(1)** | **O(1)** | **O(1)** | Prepends a new `Node<A>` at `topNode` with no shifting or resizing |
| **`pop()`** | **O(1)** | **O(1)** | **O(1)** | **O(1)** | Advances `topNode = topNode.next` in constant time |
| **`top()`** | **O(1)** | **O(1)** | **O(1)** | **O(1)** | Reads `topNode.data` directly |
| **`size()` / `isEmpty()`** | **O(1)** | **O(1)** | **O(1)** | **O(1)** | Reads maintained `stackSize` / `topNode` reference |
| **`bracketCheck(String)`** | **O(1)** *(early mismatch)* | **O(n)** | **O(n)** | **O(n)** | Scans `n` characters once; stack holds at most `n` opening brackets |



## How to Compile & Run
You need a JDK (Java 11 or newer).

```bash
javac Stack.java
java Stack
```

### Sample Test Cases Included in `main`
* `"{}"`, `"{[()]}"`, `"{[()]} () []"` $\rightarrow$ `true` (balanced)
* `"{"`, `"}"`, `"{[()}]"` $\rightarrow$ `false` (unclosed, unmatched, or improperly nested)

What I practised
Generics and a private static nested Node<A> class
Linked-list pointer handling (next links)
Using a stack to solve a matching problem
Throwing and documenting exceptions

Coursework repository: please follow your own course's academic integrity rules.







