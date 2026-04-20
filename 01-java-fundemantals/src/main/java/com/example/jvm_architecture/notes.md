# JVM Memory Model

## What is it?
JVM divides memory into 5 distinct areas, each serving a specific purpose
during program execution.

| Area | What lives here |
|------|----------------|
| **Heap** | Objects created with `new`, managed by GC |
| **Stack** | One per thread, method frames, local variables |
| **Method Area (Metaspace)** | Class metadata, static fields, bytecode |
| **PC Register** | Tracks current bytecode instruction per thread |
| **Native Method Stack** | For C/C++ native methods e.g. System.currentTimeMillis() |

## Why does it work this way?
Each area has a different lifecycle and ownership:
- Stack is thread-private — fast, auto-cleaned when method returns
- Heap is shared across threads — flexible but needs GC to clean up
- Separating metadata (Metaspace) from data (Heap) prevents class
  definitions from polluting object memory

## Code Example
```java
public class Test {
    static int counter = 0;                  // Method Area

    public static void main(String[] args) {
        int a = 5;                           // Stack
        Person p = new Person("Tutku");        // reference → Stack, object → Heap
        String name = "Carl";              // reference → Stack, value → String Pool (Heap)
        String name2 = new String("Carl"); // reference → Stack, object → Heap (outside pool)

        String x = "Carl";
        String y = "Carl";
        String z = new String("Carl");

        System.out.println(x == y);         // true  — same pool reference
        System.out.println(x == z);         // false — different heap objects
        System.out.println(x.equals(z));    // true  — same value
    }
}
```

## Key Takeaways
- `new` keyword always allocates on the Heap
- Local variables and method frames live on the Stack — auto-removed when method ends
- String literals are cached in the String Pool — JVM never duplicates them
- `==` compares references, `.equals()` compares values
- Always use `.equals()` for String comparison