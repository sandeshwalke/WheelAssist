# Bajaj Finance — Java + SQL Technical Interview Prep

Prepared for a CDAC PGCP-AC fresher technical interview, 15 September 2026.

## What the public evidence actually says

No public source can provide *every* question asked internally, so do not treat any online list as a leaked question paper. The most useful signals are:

1. A **Bajaj Finance Software Engineer report dated 8 September 2026** says its coding round had **one graph question (LeetCode “Number of Islands”), one SQL joins question, and one front-end task**. [Glassdoor report](https://www.glassdoor.com/Interview/Bajaj-Finance-Interview-Questions-E230765.htm)
2. A Bajaj Finserv campus Java/microservices candidate reported questions on **project details, API methods and PUT vs POST, threading, basic SQL, Java collections, OOP, overloading and overriding**. [GeeksforGeeks report](https://www.geeksforgeeks.org/interview-experiences/bajaj-finserv-interview-experience-for-software-developer-on-campus/)
3. Another campus report describes the backend stack as **Java + MySQL**, REST APIs and microservices, and says the technical discussion covered the resume, DBMS, Java/OOP and medium DSA. [GeeksforGeeks report](https://www.geeksforgeeks.org/interview-experiences/bajaj-finserv-interview-experience-on-campus-2023/)
4. A public Bajaj Markets Java role description (not necessarily this campus role) asks for performant Java/Spring Boot microservices, code quality, secure coding and high-throughput middleware. [Role description](https://www.bajajfinservmarkets.in/content/dam/careers/it-jds/CT631.pdf)

### Highest-priority order

1. Explain every Java/SQL/project claim on your resume.
2. Number of Islands, arrays/strings, HashMap questions, and basic linked-list/stack problems.
3. SQL joins, `GROUP BY`/`HAVING`, window functions, subqueries and indexes.
4. Core Java collections, OOP, exceptions, threads and Java 8.
5. REST/Spring Boot basics and practical finance-domain correctness.

---

## Java: high-probability questions with interview-ready answers

### 1. What are JDK, JRE and JVM?

**JVM** executes Java bytecode and gives Java platform independence. **JRE** is JVM plus the runtime libraries needed to run an application. **JDK** is JRE plus development tools such as `javac`, debugger and documentation tools.

### 2. Explain the four OOP pillars with a loan example.

**Encapsulation:** keep loan state private and expose validated methods, e.g. `makePayment()`. **Abstraction:** an interface such as `PaymentProcessor` exposes `pay()` without showing gateway logic. **Inheritance:** `HomeLoan` and `PersonalLoan` can reuse common fields from `Loan`. **Polymorphism:** code can call `calculateInterest()` on a `Loan` reference and get the correct loan-type implementation at runtime.

### 3. Overloading vs overriding?

**Overloading**: same method name, different parameter list; resolved at compile time. **Overriding**: a subclass supplies a compatible implementation of an inherited instance method; resolved at runtime. An override cannot reduce access, cannot override a `final`, `static` or `private` method, and may throw only the same or narrower checked exception.

### 4. Interface vs abstract class?

Use an **interface** for a capability/contract and multiple inheritance of type, e.g. `Payable`. Use an **abstract class** when related classes share state or implementation, e.g. common loan fields and validation. A class may implement many interfaces but extend only one class.

### 5. Why is `String` immutable?

Its value cannot change after creation. That makes it safe to share, supports the string pool, makes a `String` reliable as a map key, and prevents mutation of security-sensitive values such as class names or URLs. Reassignment creates a new object.

### 6. `==` vs `equals()`? Why must `hashCode()` agree with `equals()`?

`==` compares primitive values or object references. `equals()` compares logical content when a class implements it. If two objects are `equals() == true`, they **must** return the same `hashCode`; otherwise `HashMap`/`HashSet` may not find an existing logical key.

### 7. `StringBuilder` vs `StringBuffer`?

Both are mutable character sequences. `StringBuilder` is faster and not synchronized; use it in normal single-threaded concatenation. `StringBuffer` is synchronized and rarely needed unless the same instance is shared between threads.

### 8. `final`, `finally`, `finalize()`?

`final` prevents reassignment/inheritance/overriding depending on use. `finally` runs after `try`/`catch` for cleanup (prefer try-with-resources for closeable resources). `finalize()` was an unreliable GC hook and is deprecated; do not use it.

### 9. Checked vs unchecked exceptions?

Checked exceptions extend `Exception` but not `RuntimeException`; callers must handle or declare them, e.g. `IOException`. Unchecked exceptions extend `RuntimeException`, commonly indicating programming/input errors, e.g. `NullPointerException` or `IllegalArgumentException`. Do not use exceptions for normal control flow.

### 10. `throw` vs `throws`?

`throw` actually creates/raises an exception: `throw new IllegalArgumentException("amount")`. `throws` declares that a method may propagate checked exceptions.

### 11. ArrayList vs LinkedList?

`ArrayList` is an array: O(1) indexed access, amortized O(1) append, but O(n) middle insertion/removal due to shifting. `LinkedList` has O(n) indexed access; adding/removing through an already-known node/end is cheap, but it uses more memory. In most application code, prefer `ArrayList` unless linked-list operations genuinely dominate.

### 12. List, Set and Map?

`List` is ordered and allows duplicates. `Set` contains unique elements. `Map` stores unique keys mapped to values; keys are not a collection element set. Examples: `ArrayList`, `HashSet`, `HashMap`.

### 13. How does `HashMap` work internally?

It computes a hash from the key, selects a bucket, then uses `equals()` to locate the exact key in that bucket. Average `put/get` is O(1). Collisions form a linked structure and, in modern Java under qualifying conditions, can be treeified. It permits one null key and null values and is not thread-safe.

### 14. `HashMap` vs `ConcurrentHashMap`?

`HashMap` is not safe for concurrent modification. `ConcurrentHashMap` supports safe concurrent access with finer-grained coordination and does **not** allow null keys/values. Prefer it for a shared cache/map; do not merely wrap every map in synchronization without knowing the access pattern.

### 15. Fail-fast vs fail-safe iterator?

Most collection iterators are **fail-fast**: structural modification outside the iterator can cause `ConcurrentModificationException`; it is best-effort, not a thread-safety guarantee. Concurrent collections use weakly consistent/fail-safe-style iteration: they do not throw CME but may not show every latest update.

### 16. Comparable vs Comparator?

`Comparable<T>` defines one natural order inside the class via `compareTo`. `Comparator<T>` defines external/custom orders, e.g. sort loans by amount or due date. A `Comparator` is better when several orderings are needed.

### 17. `Runnable` vs `Callable`?

`Runnable.run()` returns nothing and cannot declare checked exceptions. `Callable.call()` returns a value and may throw checked exceptions; submit it to an executor and retrieve its result through `Future`.

### 18. `synchronized` vs `volatile`?

`synchronized` provides mutual exclusion and visibility around a monitor, so it protects compound actions such as “read, increment, write.” `volatile` guarantees visibility of a single variable’s latest write but not atomicity for `count++`. Use `AtomicInteger` or locking for atomic counters.

### 19. `wait()` vs `sleep()`?

`wait()` must be called while holding an object monitor; it releases that monitor and waits for `notify/notifyAll` or timeout. `Thread.sleep()` pauses the current thread for time and does **not** release held locks. Prefer higher-level concurrency utilities where possible.

### 20. What causes deadlock? How do you prevent it?

Deadlock occurs when threads hold resources while waiting cyclically for each other. Prevent it by acquiring locks in one fixed order, keeping lock scope small, avoiding nested locks where possible, or using timed `tryLock`/higher-level concurrent utilities.

### 21. What is a functional interface? Give examples.

It has exactly one abstract method and can be implemented with a lambda. Examples: `Predicate<T>`, `Function<T,R>`, `Consumer<T>`, `Supplier<T>`, `Runnable`. It may still have default/static methods.

### 22. `map()` vs `flatMap()` in streams?

`map` converts each input to one output, e.g. `Loan -> loanId`. `flatMap` converts each input to a stream/collection and flattens it, e.g. `Customer -> Stream<Loan>` then one stream of loans.

### 23. What is `Optional` for? What should you avoid?

It models a possibly absent return value and makes the caller choose a fallback (`orElse`, `orElseGet`) or explicit action. Avoid calling `get()` without checking and usually avoid using `Optional` for entity fields, method parameters, or serialization fields.

### 24. Heap vs stack, and what does GC do?

Each method call uses a thread’s **stack** for frames/local variables. Objects generally live on the shared **heap**. Garbage collection reclaims heap objects no longer reachable; it does not guarantee when cleanup happens, so resources such as DB connections must be closed explicitly.

### 25. Why is `Integer a = 127; Integer b = 127; a == b` sometimes true?

Wrapper objects are cached for a small range (commonly -128 to 127), so references may be identical there. It is an implementation detail you should not rely on. For numeric value comparison, use `a.equals(b)` or unbox carefully.

---

## Advanced Java / Spring Boot / REST

### 26. What are IoC and dependency injection?

Inversion of Control means Spring creates and wires application objects rather than application code constructing everything. Dependency injection supplies dependencies, ideally through a constructor. Constructor injection makes required dependencies explicit and simplifies tests.

### 27. `@Component`, `@Service`, `@Repository`, `@RestController`?

All are Spring-managed stereotypes. `@Component` is general-purpose; `@Service` marks business logic; `@Repository` marks persistence and enables persistence exception translation; `@RestController` handles web requests and returns response bodies (effectively `@Controller` + `@ResponseBody`).

### 28. What does Spring Boot auto-configuration do?

Based on dependencies and configuration, Boot supplies sensible beans automatically—for example an MVC setup when web dependencies exist. It reduces boilerplate but can be overridden by defining your own bean or properties. Starters provide compatible dependency groups.

### 29. Explain a clean request flow in a Spring REST service.

`Controller` validates/maps HTTP input → `Service` enforces business rules and transaction boundary → `Repository` persists/retrieves data → DTO maps output. Keep entities separate from API DTOs, validate input, and use a global exception handler to return consistent error responses.

### 30. POST vs PUT vs PATCH?

**POST** usually creates a resource under a collection and is not inherently idempotent. **PUT** creates/replaces the resource at a known URI and is idempotent: sending the same request repeatedly gives the same final state. **PATCH** applies a partial update; idempotence depends on the patch operation. This was explicitly reported in a past Bajaj Finserv Java technical discussion.

### 31. What makes an API RESTful?

Use resource-oriented URLs (`/loans/{id}`), standard HTTP methods/statuses, stateless requests, consistent representations (usually JSON), validation, and meaningful error responses. Use nouns rather than verbs in URLs; an action such as payment can be a subresource: `POST /loans/{id}/payments`.

### 32. Why use DTOs rather than returning JPA entities?

DTOs prevent accidental exposure of internal/sensitive fields, avoid lazy-loading serialization problems, give API versioning freedom, and let the API shape differ from the database schema.

### 33. What is JPA/Hibernate? What is lazy vs eager fetch?

JPA is the Java persistence specification; Hibernate is a common implementation. **Lazy** associations load when accessed; **eager** ones load immediately. Prefer lazy by default, then fetch exactly what the use case needs with a fetch join/entity graph to avoid unnecessary data and N+1 queries.

### 34. What is the N+1 problem?

Code first loads one parent list, then triggers one query per parent for a relation—1 + N queries. Diagnose it in logs/profiling and fix via a suitable join fetch, projection, batch fetching, or redesign of the query. Do not change every association to eager.

### 35. What does `@Transactional` provide?

It defines an atomic unit of database work: successful work commits; failure rolls back according to rollback rules. Transactions should be short. By default, Spring rolls back on unchecked exceptions; configure checked-exception behavior when needed.

### 36. What is idempotency, and why does finance care?

An operation is idempotent if repeated identical requests have the same effect as one request. A payment/EMI API must not debit twice when a client retries after a timeout. Use an idempotency key stored with the request/result plus a unique constraint and transactionally return the original result for repeats.

### 37. How would you make a payment endpoint safe?

Authenticate and authorize the user; validate amount/account state; use decimal monetary values (`BigDecimal`, never `double`); enforce idempotency; perform debit/ledger record atomically; use database constraints; log/audit safely without secrets; return clear status; and handle downstream gateway retries carefully.

### 38. Why `BigDecimal` for money?

Binary floating point cannot exactly represent many decimal fractions, so `double` can introduce rounding errors. Use `BigDecimal` created from a string/value (`new BigDecimal("10.25")`), a defined scale, and explicit rounding mode.

### 39. What is a microservice? What are its trade-offs?

A microservice is a small independently deployable service focused on one business capability, communicating over network APIs/events. Benefits are independent deployment and scaling; costs are network failures, distributed tracing, data consistency, operational complexity and harder testing. Do not choose it for a tiny system without a clear boundary.

### 40. How would you handle failure of another service?

Set timeouts; retry only safe/idempotent transient operations with backoff; use a circuit breaker and fallback when appropriate; propagate correlation IDs for tracing; monitor errors/latency; and avoid an unbounded retry storm. For money movement, do not blindly retry a non-idempotent call.

### 41. Authentication vs authorization; JWT caveat?

Authentication proves identity; authorization checks permission. A JWT is a signed token carrying claims, not automatically “secure.” Validate its signature, issuer, audience, expiry and scopes; use HTTPS; never put secrets in it; and design revocation/short token life for sensitive systems.

---

## SQL: highest-probability questions with answers

Use the syntax your course/database uses (MySQL, PostgreSQL, Oracle and SQL Server differ slightly). State assumptions before writing a query.

### 42. DDL, DML, DCL and TCL?

**DDL** defines schema: `CREATE`, `ALTER`, `DROP`, `TRUNCATE`. **DML** changes/reads rows: `SELECT`, `INSERT`, `UPDATE`, `DELETE`. **DCL** controls permissions: `GRANT`, `REVOKE`. **TCL** manages transactions: `COMMIT`, `ROLLBACK`, `SAVEPOINT`.

### 43. Primary key vs unique key vs foreign key?

A primary key uniquely identifies each row and is not null (one per table, possibly composite). A unique constraint also prevents duplicate non-null values (null behavior is DB-specific). A foreign key references a key in another table and preserves referential integrity.

### 44. `WHERE` vs `HAVING`?

`WHERE` filters individual rows **before** grouping/aggregation. `HAVING` filters groups **after** `GROUP BY`. Example: filter 2026 payments in `WHERE`, then require `SUM(amount) > 100000` in `HAVING`.

### 45. Explain joins.

`INNER JOIN` returns matching rows only. `LEFT JOIN` returns every left row and matching right values (or NULLs). `RIGHT JOIN` mirrors it. `FULL OUTER JOIN` returns all rows from both sides when supported. `CROSS JOIN` is every combination. In finance reporting, use a left join plus `WHERE right.id IS NULL` to find customers with no payment.

### 46. `DELETE` vs `TRUNCATE` vs `DROP`?

`DELETE` removes selected rows and can use `WHERE`; it is row-oriented. `TRUNCATE` removes all table rows quickly and generally cannot filter. `DROP` removes the table definition itself. Exact rollback/identity behavior differs across DB engines, so name your database in an interview.

### 47. What is normalization? When might you denormalize?

Normalization reduces repeated data and update anomalies: 1NF has atomic values, 2NF removes partial dependency on a composite key, and 3NF removes transitive dependency. Denormalize deliberately for a measured read-performance/reporting need, while controlling duplicate-data consistency.

### 48. What is an index? Why can it hurt?

An index is a data structure enabling faster lookup/sort/join for selected columns. It costs storage and makes inserts/updates/deletes slower because it must be maintained. Index selective, frequently filtered/joined columns and inspect the execution plan; avoid indexing every column.

### 49. Clustered vs non-clustered index?

A clustered index determines the physical/primary row ordering conceptually (database implementation varies; typically one). A non-clustered index is a separate structure pointing to rows and many may exist. This terminology is strongest in SQL Server; explain the database-specific behavior rather than pretending it is universal.

### 50. What is a view?

A view is a saved query that presents selected/derived data like a virtual table. It can simplify secure reporting by exposing only approved columns/rows. A materialized view stores results physically and needs refresh; support differs by database.

### 51. `RANK`, `DENSE_RANK`, `ROW_NUMBER`?

For sorted values `100, 100, 90`: `ROW_NUMBER` gives 1,2,3; `RANK` gives 1,1,3 (gap after tie); `DENSE_RANK` gives 1,1,2 (no gap). Use `ROW_NUMBER` when you need exactly one deterministic row per group—add a tie-breaker to `ORDER BY`.

### 52. `COUNT(*)` vs `COUNT(column)`?

`COUNT(*)` counts rows, including rows where columns are null. `COUNT(column)` counts only non-null values of that column. `COUNT(DISTINCT column)` counts distinct non-null values.

### 53. What is a correlated subquery? CTE?

A correlated subquery refers to the outer row and may logically run per outer row; it is useful but should be checked for performance. A CTE (`WITH ...`) is a named query expression that improves readability and can be recursive. It is not automatically a performance optimization.

### 54. Explain ACID and isolation levels.

**Atomicity:** all or none. **Consistency:** constraints/rules remain valid. **Isolation:** concurrent transactions behave safely. **Durability:** committed data survives failure. Isolation balances anomalies versus concurrency: read uncommitted, read committed, repeatable read, serializable. Exact semantics vary by engine.

### 55. How do you prevent SQL injection in Java?

Use parameterized `PreparedStatement`/JPA parameter binding, never concatenate untrusted input into SQL. Validate allowed values, use least-privilege DB accounts, and do not leak raw database errors to clients.

---

## SQL queries to type without help

Assume tables:

```sql
employees(id, name, department_id, salary, manager_id)
customers(id, name)
loans(id, customer_id, principal, status)
payments(id, loan_id, amount, paid_at)
```

### 56. Show every loan with its customer name.

```sql
SELECT l.id, c.name, l.principal, l.status
FROM loans l
JOIN customers c ON c.id = l.customer_id;
```

### 57. Customers with no loan (anti-join).

```sql
SELECT c.id, c.name
FROM customers c
LEFT JOIN loans l ON l.customer_id = c.id
WHERE l.id IS NULL;
```

### 58. Loans whose total received payment is above 100,000.

```sql
SELECT l.id, SUM(p.amount) AS total_paid
FROM loans l
JOIN payments p ON p.loan_id = l.id
GROUP BY l.id
HAVING SUM(p.amount) > 100000;
```

### 59. Second-highest distinct salary.

```sql
SELECT salary
FROM (
  SELECT salary, DENSE_RANK() OVER (ORDER BY salary DESC) AS rnk
  FROM employees
) x
WHERE rnk = 2;
```

If the interviewer asks for the employee(s), select `id, name, salary` in the inner query too. If no second distinct salary exists, this returns no row—say that explicitly.

### 60. Find duplicate employee names.

```sql
SELECT name, COUNT(*) AS occurrences
FROM employees
GROUP BY name
HAVING COUNT(*) > 1;
```

### 61. Employees earning more than their manager.

```sql
SELECT e.name AS employee, e.salary, m.name AS manager, m.salary AS manager_salary
FROM employees e
JOIN employees m ON m.id = e.manager_id
WHERE e.salary > m.salary;
```

### 62. Top three salaries in each department.

```sql
WITH ranked AS (
  SELECT department_id, name, salary,
         DENSE_RANK() OVER (
           PARTITION BY department_id ORDER BY salary DESC
         ) AS salary_rank
  FROM employees
)
SELECT department_id, name, salary
FROM ranked
WHERE salary_rank <= 3;
```

`DENSE_RANK` includes ties. Use `ROW_NUMBER` when exactly three rows per department are required.

### 63. Monthly payment totals.

```sql
SELECT DATE_TRUNC('month', paid_at) AS month, SUM(amount) AS total_paid
FROM payments
GROUP BY DATE_TRUNC('month', paid_at)
ORDER BY month;
```

`DATE_TRUNC` is PostgreSQL syntax. In MySQL use `DATE_FORMAT(paid_at, '%Y-%m-01')`; in SQL Server use an appropriate month-start expression. Mention that adaptation.

### 64. Running payment total per loan.

```sql
SELECT loan_id, paid_at, amount,
       SUM(amount) OVER (
         PARTITION BY loan_id
         ORDER BY paid_at, id
         ROWS BETWEEN UNBOUNDED PRECEDING AND CURRENT ROW
       ) AS running_total
FROM payments;
```

### 65. Find loans that have never received a payment.

```sql
SELECT l.id, l.customer_id, l.principal
FROM loans l
WHERE NOT EXISTS (
  SELECT 1 FROM payments p WHERE p.loan_id = l.id
);
```

### 66. Query is slow—what do you check?

Start with the actual query and parameters, inspect `EXPLAIN`/execution plan, row counts and joins, then check missing/unused indexes, non-sargable predicates (e.g. function on indexed column), unnecessary `SELECT *`, N+1 application queries, lock waits and stale statistics. Measure before and after; an index is not a blind answer.

---

## Coding questions you should be ready to share-screen

### 67. Number of Islands (the current reported question)

Given a `char[][]` containing `'1'` (land) and `'0'` (water), count connected land components in four directions. Use DFS/BFS, mark visited cells, and scan every cell. Time O(rows × columns); space O(rows × columns) in the worst case due to recursion/queue.

```java
int numIslands(char[][] grid) {
    if (grid == null || grid.length == 0) return 0;
    int count = 0;
    for (int r = 0; r < grid.length; r++) {
        for (int c = 0; c < grid[0].length; c++) {
            if (grid[r][c] == '1') {
                count++;
                flood(grid, r, c);
            }
        }
    }
    return count;
}

void flood(char[][] grid, int r, int c) {
    if (r < 0 || c < 0 || r == grid.length || c == grid[0].length
            || grid[r][c] != '1') return;
    grid[r][c] = '0';
    flood(grid, r + 1, c); flood(grid, r - 1, c);
    flood(grid, r, c + 1); flood(grid, r, c - 1);
}
```

Say that for a very large grid you would use iterative BFS/DFS to avoid stack overflow, and that this mutates the input; use a separate `visited` array if mutation is not allowed.

### 68. First non-repeated character

```java
char firstUnique(String s) {
    Map<Character, Integer> freq = new LinkedHashMap<>();
    for (char ch : s.toCharArray()) freq.merge(ch, 1, Integer::sum);
    for (char ch : s.toCharArray()) if (freq.get(ch) == 1) return ch;
    return '\0'; // clearly document the “not found” contract
}
```

Time O(n), space O(k). A two-pass `HashMap` also works.

### 69. Valid parentheses

Use a stack. Push opening brackets. For each closing bracket, the stack must be non-empty and its popped opening bracket must match. At the end the stack must be empty. Time O(n), space O(n).

### 70. Reverse a linked list

Maintain `previous`, `current`, `next`; reverse one `next` pointer at a time. Time O(n), extra space O(1). Be ready to mention null and one-node cases.

### 71. Two Sum

Scan once with `Map<value, index>`. For each `x`, check whether `target - x` has already appeared; otherwise store `x`. Time O(n), space O(n). Explain duplicate-value handling.

### 72. LRU cache (stretch)

Use a `HashMap<key, node>` for O(1) lookup and a doubly linked list for O(1) move-to-most-recent and eviction. Java’s `LinkedHashMap` can implement it cleanly; explain the design before coding.

---

## Project and finance-domain questions

### “Explain your project in two minutes.”

Use this exact structure: **problem → users → architecture → your contribution → one difficult decision → result**. Example: “I built a loan/expense-management REST application. It has a Spring Boot API, JPA/MySQL persistence and React UI. I owned the payment/transaction module, validated input and used DTOs plus global exception handling. The tricky part was preventing duplicate submission, so I added a unique request identifier and handled repeat requests safely. I tested the service and can show the API flow.” Only say what is true of your own project.

### “How would you model an EMI/payment system?”

Keep `Customer`, `Loan`, `InstallmentSchedule`, `Payment`, and immutable `LedgerEntry` concepts separate. A payment references a loan/installment, carries amount/time/status/idempotency key, and is recorded atomically with balance updates. Use `BigDecimal`, validation and audit history. Do not delete financial records casually; use status/reversal/audit rules.

### “Why do you want to work at Bajaj Finance?”

“I want to work on Java systems where correctness, security and reliability matter to real customers. Bajaj Finance’s lending and digital-finance scale makes core Java, SQL and resilient APIs directly relevant. My CDAC training and project work have made me comfortable with Java, databases and REST services, and I am keen to learn the production practices behind high-volume financial applications.” Personalize it; do not claim internal facts you cannot support.

---

## 48-hour preparation plan

**Today:** revise questions 1–25 aloud; type queries 56–65 without copying; prepare your 2-minute project explanation; solve Number of Islands twice (DFS then BFS).

**Day before:** revise Spring/REST questions 26–41; practise two SQL joins and one window-function question on a blank editor; solve two array/string and one linked-list/stack problem; conduct a 30-minute mock interview on camera.

**Interview day:** use a quiet, well-lit place; keep your resume, project repository/readme and a blank editor ready; test audio, camera, power and internet backup; narrate assumptions and complexity while coding; when unsure, ask a short clarifying question and reason aloud.

## Final shortlist: memorise these 15

1. `HashMap` internals, `equals`/`hashCode`.
2. ArrayList vs LinkedList; List/Set/Map.
3. Overloading vs overriding; interface vs abstract class.
4. String immutability; `==` vs `equals`.
5. Checked vs unchecked exceptions.
6. `synchronized` vs `volatile`; `wait` vs `sleep`.
7. Java 8 streams, lambda, Optional.
8. POST vs PUT; HTTP status codes; REST flow.
9. DI/IoC; Spring stereotypes; `@Transactional`.
10. JPA lazy loading and N+1.
11. SQL joins; `WHERE` vs `HAVING`.
12. `RANK` vs `DENSE_RANK` vs `ROW_NUMBER`.
13. Indexes and query-plan approach.
14. Second-highest salary, top N per group, anti-join.
15. Number of Islands plus your project and a finance-safe payment design.
