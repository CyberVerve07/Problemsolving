# 25 Core Java Real "Nightmare" Scenarios (0–10 Years Experience)

Real bugs and production traps interviewers love to ask — explained clearly with broken vs fixed code wherever needed.

---

## Level 1: 0–2 Years (Foundations & Silent Traps)

### 1. The `Integer` Caching Trap (`127 == 127` is `true`, `128 == 128` is `false`)
**Nightmare:** Your code passes every unit test with small IDs (`id = 5`, `id = 100`), then fails in production when user IDs cross `127`.

```java
Integer a = 127, b = 127;
System.out.println(a == b); // true (cached)

Integer x = 128, y = 128;
System.out.println(x == y); // false (different objects!)
System.out.println(x.equals(y)); // true (value check)
```

**Why & Fix:** Java caches `Integer` objects from `-128` to `127`. `==` compares references, not values. Always use `.equals()` (or `Objects.equals(x, y)` to avoid `NullPointerException`) for wrapper classes.

---

### 2. Mutable Key in a `HashMap` ("Ghost Entry")
**Nightmare:** You put a `User` object into a `HashMap`, later update its `email` or `name`, and suddenly `map.get(user)` returns `null` — even though the entry is still inside the map causing a memory leak!

```java
class User {
    String name;
    User(String name) { this.name = name; }
    @Override public int hashCode() { return Objects.hash(name); }
    @Override public boolean equals(Object o) {
        return o instanceof User u && Objects.equals(name, u.name);
    }
}

Map<User, String> map = new HashMap<>();
User u = new User("Amit");
map.put(u, "ADMIN");
u.name = "Rahul"; // hashCode changed after insert!
System.out.println(map.get(u)); // null (looks in wrong bucket)
```

**Why & Fix:** `HashMap` stores the entry in the bucket computed at `put()` time. Changing fields used in `hashCode()` makes it unreachable. Always use **immutable keys** (like `String`, `Integer`, `UUID`, or an immutable class).

---

### 3. Overriding `equals()` Without `hashCode()`
**Nightmare:** Two `Employee` objects have the same `id`, `e1.equals(e2)` is `true`, yet `HashSet` stores both of them as duplicates and `HashMap` can't find `e1` using `e2`.

```java
// Fix: always override both together
@Override
public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof Employee e)) return false;
    return id == e.id;
}

@Override
public int hashCode() {
    return Objects.hash(id);
}
```

**Why & Fix:** The contract says: if `a.equals(b)` is `true`, `a.hashCode() == b.hashCode()` **must** be `true`. Without matching `hashCode()`, hash-based collections put equal objects in different buckets.

---

### 4. `ConcurrentModificationException` in a For-Each Loop
**Nightmare:** Removing expired items from an `ArrayList` while iterating with `for (Item i : list)` crashes in production whenever more than one item matches.

```java
// Broken
for (String s : list) {
    if (s.equals("BAD")) list.remove(s); // throws ConcurrentModificationException
}

// Fixed (cleanest in Java 8+)
list.removeIf(s -> s.equals("BAD"));

// Or using Iterator
Iterator<String> it = list.iterator();
while (it.hasNext()) {
    if (it.next().equals("BAD")) it.remove();
}
```

**Why & Fix:** Modifying a collection structurally outside its iterator updates `modCount`, triggering the fail-fast check. Use `removeIf()` or `Iterator.remove()`.

---

### 5. `finally` Block Overriding `return` and Swallowing Exceptions
**Nightmare:** A method throws a critical `RuntimeException`, yet the caller silently receives `"OK"` with zero stack trace in logs!

```java
static String broken() {
    try {
        throw new RuntimeException("DB crashed!");
    } finally {
        return "OK"; // silently swallows the exception!
    }
}
```

**Why & Fix:** A `return` or `throw` inside `finally` replaces the pending exception or return value from `try`/`catch`. Never `return` from `finally`; use `try-with-resources` for cleanup instead.

---

### 6. `String` Concatenation Inside a Loop (CPU & GC Storm)
**Nightmare:** Building a 50,000-line CSV/log string with `result += line;` makes an API take 20+ seconds and trigger constant GC pauses.

```java
// Broken: creates a new char/byte array every iteration -> O(n^2)
String csv = "";
for (String row : rows) {
    csv = csv + row + "\n";
}

// Fixed: O(n)
StringBuilder sb = new StringBuilder();
for (String row : rows) {
    sb.append(row).append('\n');
}
String csv = sb.toString();
```

**Why & Fix:** `String` is immutable, so `+` inside a loop repeatedly copies the whole accumulated string. Use `StringBuilder` (or `String.join()`).

---

## Level 2: 2–5 Years (OOP, Collections, Streams & Precision)

### 7. `Arrays.asList()` and `List.of()` Throwing `UnsupportedOperationException`
**Nightmare:** You pass a list created with `Arrays.asList("A", "B")` or `List.of("A", "B")` to a helper method that calls `list.add("C")`, crashing at runtime.

```java
List<String> fixed = Arrays.asList("A", "B"); // fixed-size, allows set(), NO add/remove
List<String> immutable = List.of("A", "B");   // completely unmodifiable, NO nulls!

// Fix when mutability is needed
List<String> mutable = new ArrayList<>(Arrays.asList("A", "B"));
mutable.add("C");
```

**Why & Fix:** `Arrays.asList()` wraps an array (fixed size); `List.of()` returns an immutable list (and rejects `null` with `NullPointerException`). Wrap in `new ArrayList<>(...)` if you need to mutate it.

---

### 8. `Collectors.toMap()` Crash: Duplicate Keys or `null` Values
**Nightmare:** A stream works fine on dev data, then crashes in production with `IllegalStateException: Duplicate key` or a surprise `NullPointerException` when a field is `null`.

```java
// Broken if duplicate IDs exist or getCity() returns null
Map<Integer, String> m = users.stream()
    .collect(Collectors.toMap(User::getId, User::getCity));

// Fixed for duplicate keys (keep latest)
Map<Integer, String> safe = users.stream()
    .collect(Collectors.toMap(
        User::getId,
        u -> u.getCity() == null ? "UNKNOWN" : u.getCity(),
        (oldVal, newVal) -> newVal // merge function
    ));
```

**Why & Fix:** `Collectors.toMap()` throws on duplicate keys unless you pass a merge function, and internally uses `Objects.requireNonNull()` on values (even though `HashMap` allows `null` values!).

---

### 9. Stream Reuse & Shared Mutable State in `parallelStream()`
**Nightmare:** Reusing a `Stream` throws `IllegalStateException`, while doing `list.add(x)` inside `parallelStream().forEach(...)` silently drops elements or throws `ArrayIndexOutOfBoundsException`.

```java
// Broken: race condition on non-thread-safe ArrayList
List<Integer> out = new ArrayList<>();
nums.parallelStream().forEach(out::add);

// Fixed: stateless reduction with collect()
List<Integer> out = nums.parallelStream()
    .map(n -> n * 2)
    .toList();
```

**Why & Fix:** Streams are single-use pipelines. Never mutate shared collections inside `forEach()`; collect results cleanly using `collect()` / `.toList()`.

---

### 10. Shallow Copy vs Deep Copy Trap
**Nightmare:** You copy a `Order` object, apply a discount/address change to the copy, and the original `Order` in memory silently changes too!

```java
// Shallow copy shares the same Address/items reference
// Fix: copy nested mutable objects too (copy constructor)
class Order {
    String id;
    List<String> items;

    Order(Order other) {
        this.id = other.id;
        this.items = new ArrayList<>(other.items); // defensive copy
    }
}
```

**Why & Fix:** Copying only top-level fields shares references to mutable nested objects. Prefer copy constructors that copy nested mutable fields.

---

### 11. Java `record` Is NOT Deeply Immutable
**Nightmare:** A developer assumes a `record` protects internal state, passes a `List` into it, and the caller later calls `list.clear()` — mutating the `record`!

```java
// Broken: shallow immutability
record Team(String name, List<String> members) {}

// Fixed: compact constructor with defensive copy
record Team(String name, List<String> members) {
    Team {
        members = List.copyOf(members); // unmodifiable copy
    }
}
```

**Why & Fix:** `record` makes fields `final`, not the objects they point to. Use `List.copyOf()` (or `Collections.unmodifiableList(new ArrayList<>(...))` if nulls are possible) in the compact constructor.

---

### 12. Money Calculation Trap: `double` & `new BigDecimal(double)`
**Nightmare:** Checkout invoice totals are off by `0.00000000000000004` (`0.1 + 0.2 = 0.30000000000000004`), breaking payment reconciliation.

```java
System.out.println(0.1 + 0.2);               // 0.30000000000000004
System.out.println(new BigDecimal(0.1));     // 0.100000000000000005551115123... (BAD!)

// Fixed
BigDecimal a = new BigDecimal("0.1");
BigDecimal b = BigDecimal.valueOf(0.2);
System.out.println(a.add(b));                // 0.3
```

**Why & Fix:** Binary floating-point (`double`/`float`) cannot represent base-10 decimals like `0.1` exactly. Always use `BigDecimal` with `String` constructor or `BigDecimal.valueOf()`, and compare with `compareTo() == 0` (not `equals()`, which checks scale: `2.0` vs `2.00`).

---

### 13. `Optional.orElse()` Executing Expensive Calls Even When Present
**Nightmare:** You cache a user lookup and write `findInCache(id).orElse(fetchFromDb(id))` — yet your DB is STILL hit on 100% of cache hits!

```java
// Broken: fetchFromDb(id) runs ALWAYS (eager evaluation)
User u = findInCache(id).orElse(fetchFromDb(id));

// Fixed: fetchFromDb(id) runs ONLY if Optional is empty (lazy)
User u = findInCache(id).orElseGet(() -> fetchFromDb(id));
```

**Why & Fix:** Java evaluates method arguments before calling `orElse()`. Use `orElse()` only for constants/pre-computed values, and `orElseGet(Supplier)` for DB/API/expensive calls.

---

## Level 3: 5–8 Years (Multithreading & Concurrency Nightmares)

### 14. `volatile` Does NOT Make `count++` Thread-Safe
**Nightmare:** A request counter marked `volatile int count = 0;` is incremented by 10 threads 1,000 times each. Expected: `10000`. Actual: `7432`.

```java
// Broken: count++ is 3 steps (read -> modify -> write), not atomic
volatile int count = 0;

// Fixed
AtomicInteger count = new AtomicInteger(0);
count.incrementAndGet(); // atomic CAS operation
```

**Why & Fix:** `volatile` guarantees **visibility** and **ordering** across threads, NOT **atomicity**. Use `AtomicInteger` / `LongAdder` / `synchronized` for compound operations.

---

### 15. `ConcurrentHashMap` Check-Then-Act Race Condition
**Nightmare:** Developers switch from `HashMap` to `ConcurrentHashMap`, yet duplicate entries/objects are still created under high concurrency.

```java
// Broken: two threads can both see !containsKey(k) at the same time
if (!cache.containsKey(key)) {
    cache.put(key, loadFromDb(key));
}

// Fixed: atomic per-key computation
Value v = cache.computeIfAbsent(key, this::loadFromDb);
```

**Why & Fix:** Individual `ConcurrentHashMap` calls are thread-safe, but combining `containsKey` + `put` is not atomic. Use `computeIfAbsent()`, `putIfAbsent()`, or `merge()`.

---

### 16. Deadlock from Inconsistent Lock Ordering
**Nightmare:** Thread 1 transfers `A -> B`, Thread 2 transfers `B -> A`. Both freeze forever at 100% latency while CPU drops to 0%!

```java
// Thread 1: synchronized (accA) { synchronized (accB) { ... } }
// Thread 2: synchronized (accB) { synchronized (accA) { ... } } // DEADLOCK!

// Fixed: always acquire locks in a consistent global order (e.g., by account ID)
Account first  = from.id < to.id ? from : to;
Account second = from.id < to.id ? to : from;
synchronized (first) {
    synchronized (second) {
        // safe transfer
    }
}
```

**Why & Fix:** Circular wait causes deadlock. Always lock resources in the exact same order, or use `ReentrantLock.tryLock(timeout)` with backoff. Detect in production with `jcmd <pid> Thread.print`.

---

### 17. `ThreadLocal` Data Leak & Memory Leak in Thread Pools
**Nightmare:** In a Spring Boot / Tomcat app, User B suddenly sees User A's tenant/auth context, and memory slowly climbs until `OutOfMemoryError`.

```java
try {
    userContext.set(currentUser);
    processRequest();
} finally {
    userContext.remove(); // MANDATORY in thread pools!
}
```

**Why & Fix:** Web servers reuse worker threads. If you don't call `remove()` in `finally`, the next request on that same thread inherits the previous user's data and retains object references forever.

---

### 18. `Executors.newFixedThreadPool()` Causing `OutOfMemoryError`
**Nightmare:** A downstream API slows down from 50ms to 5s. Suddenly your Java service crashes with `OutOfMemoryError: Java heap space` even though threads are capped at 10!

```java
// Broken: unbounded LinkedBlockingQueue (Integer.MAX_VALUE) keeps piling up tasks
ExecutorService bad = Executors.newFixedThreadPool(10);

// Fixed: bounded queue + explicit rejection policy
ExecutorService good = new ThreadPoolExecutor(
    10, 20, 60L, TimeUnit.SECONDS,
    new ArrayBlockingQueue<>(100),
    new ThreadPoolExecutor.CallerRunsPolicy() // backpressure
);
```

**Why & Fix:** `newFixedThreadPool` and `newSingleThreadExecutor` use an unbounded queue by default. Always configure `ThreadPoolExecutor` with a bounded queue and a deliberate `RejectedExecutionHandler`.

---

### 19. `CompletableFuture.supplyAsync()` Starving `ForkJoinPool.commonPool()`
**Nightmare:** Calling blocking HTTP/DB code inside `CompletableFuture.supplyAsync()` without an executor slows down unrelated `parallelStream()` and async tasks across the whole JVM.

```java
// Broken: blocks shared ForkJoinPool.commonPool() (size ~ CPU cores)
CompletableFuture.supplyAsync(() -> callSlowExternalApi());

// Fixed: pass a dedicated bounded executor for I/O blocking work
ExecutorService ioPool = Executors.newFixedThreadPool(20); // or bounded ThreadPoolExecutor
CompletableFuture.supplyAsync(() -> callSlowExternalApi(), ioPool)
    .orTimeout(2, TimeUnit.SECONDS)
    .exceptionally(ex -> fallbackValue());
```

**Why & Fix:** `commonPool()` is meant for CPU-bound work. Always isolate blocking I/O on a dedicated executor and set timeouts + exception handlers so failures aren't swallowed silently.

---

## Level 4: 8–10 Years (JVM Internals, Memory Leaks & Production Nightmares)

### 20. `OutOfMemoryError: Java heap space` (Even With GC Running!)
**Nightmare:** You have garbage collection running, yet heap climbs in a sawtooth pattern straight to 100% until crash.

**Common Culprits:**
- Unbounded `static Map` / in-memory cache with no eviction or TTL.
- Event listeners registered and never unregistered.
- Loading huge DB tables or files completely into a `List` instead of paging/streaming.

**Investigation Playbook:**
1. Capture heap dump (`-XX:+HeapDumpOnOutOfMemoryError` or `jcmd <pid> GC.heap_dump file.hprof`).
2. Open in Eclipse MAT / VisualVM → check **Dominator Tree** & **Path to GC Roots**.
3. Fix the retention path or bound the collection (LRU/TTL cache).

---

### 21. `OutOfMemoryError: Metaspace`
**Nightmare:** Heap usage looks totally healthy (40%), yet the JVM crashes with `OutOfMemoryError: Metaspace`.

**Why & Fix:** Metaspace stores **class metadata** in native memory (not heap). Causes include:
- Dynamically generating proxies/classes endlessly (CGLIB, Groovy, bytecode libs) without caching.
- ClassLoader leaks during hot redeploys (static references holding onto old classloaders).

Inspect loaded classes with `jcmd <pid> GC.class_stats` / classloader histograms, reuse generated proxy classes, and set a sane `-XX:MaxMetaspaceSize` so it fails fast with diagnostics.

---

### 22. `StackOverflowError` From Bidirectional `toString()` / `equals()` / `hashCode()`
**Nightmare:** Logging an object (`log.info("Order: {}", order)`) crashes the request thread with `StackOverflowError`!

```java
class Order {
    List<OrderItem> items; // toString() prints items
}
class OrderItem {
    Order order; // toString() prints order -> infinite recursion!
}
```

**Why & Fix:** Deep or cyclic method calls exhaust the thread's call stack (default ~1 MB). Exclude back-references from `toString()`, `equals()`, and `hashCode()` (e.g., `@ToString.Exclude` / `@EqualsAndHashCode.Exclude` in Lombok).

---

### 23. Broken Double-Checked Locking Singleton (Missing `volatile`)
**Nightmare:** Very rarely under heavy startup concurrency, one thread gets a **half-initialized** Singleton object and throws `NullPointerException` on its fields.

```java
// Broken without volatile due to instruction reordering
private static Singleton instance;

// Fixed (Option 1): volatile
private static volatile Singleton instance;

// Fixed (Option 2 - cleanest, lazy & lock-free): Bill Pugh Holder
public class Singleton {
    private Singleton() {}
    private static class Holder {
        private static final Singleton INSTANCE = new Singleton();
    }
    public static Singleton getInstance() {
        return Holder.INSTANCE;
    }
}
```

**Why & Fix:** `instance = new Singleton()` involves (1) allocate memory, (2) run constructor, (3) assign reference. Without `volatile`, the JVM/CPU may reorder steps 2 and 3, exposing a partially constructed object. The static inner `Holder` (or `enum` singleton) avoids this completely.

---

### 24. `ClassNotFoundException` vs `NoClassDefFoundError` & Static Init Failure
**Nightmare:** A class fails once in a `static {}` block during startup; every later call fails with a confusing `NoClassDefFoundError: Could not initialize class ...`!

**Difference:**
- `ClassNotFoundException` (**checked**): class wasn't found when loaded dynamically (`Class.forName(...)`).
- `NoClassDefFoundError` (**Error**): class existed at compile time, but failed at runtime (missing JAR on runtime classpath, **or** an earlier `ExceptionInInitializerError` in its `static` block poisoned the class!).

**Fix:** Always look at the **first** `ExceptionInInitializerError` in logs — the later `NoClassDefFoundError` is just the symptom.

---

### 25. `try-with-resources` Suppressed Exceptions Mystery
**Nightmare:** Both the `try` block AND `close()` throw exceptions. In old `try/finally`, the `close()` exception **hid** the real root-cause exception!

```java
// Old try/finally: close() exception overwrites the original exception!
// Modern try-with-resources: preserves the primary exception and attaches close() exception as suppressed
try (MyResource r = new MyResource()) {
    throw new IOException("Primary failure");
} catch (IOException e) {
    // e is "Primary failure"
    // e.getSuppressed() contains the exception thrown by r.close()
}
```

**Why & Fix:** `try-with-resources` keeps the real root-cause exception visible and attaches secondary cleanup exceptions via `getSuppressed()`. Always prefer it over manual `finally { resource.close(); }`, and never depend on `finalize()` for resource cleanup (unpredictable, deprecated for removal).
