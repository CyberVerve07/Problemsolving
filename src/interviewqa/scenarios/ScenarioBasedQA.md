# Scenario-Based Interview Q&A (All Chapters)

Source: *Java Backend Developer — Short Answer Handbook*

All practical, troubleshooting, design, and real-world scenario questions from the handbook grouped by topic.

---

## Project, Behavioral & Production Debugging

### Q8. What was the most challenging production issue you resolved? Explain your debugging approach.

I use a structured incident story: impact, symptoms, investigation, root cause, mitigation and permanent fix. I correlate timestamps across logs, metrics and traces, compare healthy and unhealthy instances, and inspect recent changes and dependency health.

I avoid jumping to a solution before confirming evidence. After recovery, I document the root cause, add missing alerts or tests, and identify preventive actions. I share only incidents I personally worked on.

---

### Q9. How do you handle incomplete requirements, changing priorities and urgent sprint tasks?

I first clarify the business outcome, users affected, acceptance criteria, dependencies and what is explicitly out of scope. If something remains ambiguous, I document assumptions and ask the product owner or relevant stakeholder to confirm them.

When priorities change, I communicate impact on current commitments, identify the smallest safe deliverable and re-plan with the team. For urgent work, I protect quality through focused testing, peer review and clear follow-up tasks rather than silently bypassing safeguards.

---

### Q10. How do you handle code review disagreements and feedback from reviewers?

I treat review comments as a way to improve correctness, readability, security and maintainability rather than as personal criticism. I ask for the underlying concern when a suggestion is unclear and support my position with code behaviour, tests or documented standards.

If two approaches are both valid, I align with the team's conventions and discuss trade-offs with the reviewer. I update the code or explain respectfully why a change may introduce a problem.

---

## Microservices & Design Refactoring

### Q24. A downstream service becomes unavailable and multiple upstream services start failing. How would you investigate and prevent cascading failures?

I would identify the failing dependency, map affected request paths and correlate latency, timeout and error-rate increases. I would inspect thread pools, connection pools, retry volume and queue depth to see whether callers are accumulating blocked work.

To contain the incident, I would enforce timeouts, bounded retries with backoff and jitter, circuit breakers, bulkheads and load shedding. I would provide safe fallback behaviour where possible, recover the dependency and then add alerts and failure-injection tests.

---

### Q32. You have a service class containing 2,000 lines of code and multiple responsibilities. How would you refactor it using SOLID and design patterns?

I would first protect existing behaviour with characterization tests and identify responsibilities, dependencies and change hotspots. Then I would extract cohesive components such as validation, pricing, inventory coordination and notification orchestration behind clear interfaces.

I would use Strategy for genuinely variable rules and a facade/orchestrator for the workflow, while keeping transactions and ownership explicit. I would refactor incrementally, preserve Application Programming Interface (API) behaviour and measure whether the design became easier to test and change.

---

## Core Java, Collections & Stream API

### Q40. How many objects are created, and what are the results of these comparisons?

```java
String s1 = "abc";
String s2 = new String("abc");
String s3 = new String("xyz");
String s4 = s2;
String s5 = s1;
System.out.println(s4 == s2);
System.out.println(s2.equals(s1));
```

Assuming the literals are not already in the pool, the literals `"abc"` and `"xyz"` create or reuse two pooled `String` objects. The two `new String` expressions create two additional heap `String` objects, so there are four distinct `String` objects in the simple fresh-pool scenario.

`s4` and `s2` refer to the same object, so the first output is `true`. `s2` and `s1` have equal contents, so `equals()` returns `true` for the second output. The exact number of newly allocated pooled objects can differ if those literals were already interned.

---

### Q50. What happens if a mutable custom object is used as a `HashMap` key?

If fields used by `hashCode()` or `equals()` change after insertion, the key may no longer be found in the bucket where it was stored. The entry can remain in the map but become effectively unreachable through normal lookup.

I prefer immutable key objects with stable equality and hash codes. If a mutable object must be used, fields participating in equality must not change while it is a key.

---

### Q56. Given an `Employee` list, how would you find the highest-paid employee in each department, group employees by department and remove duplicates using Stream API?

I would group employees by department using `Collectors.groupingBy(Employee::getDepartment)`, and use a downstream `maxBy` comparator on salary to find the highest-paid employee in each group. I would handle departments with empty or missing salary data explicitly.

For duplicates, I first define what makes two employees duplicates—employee ID, email or full object equality. Then I use `distinct()` only if `equals()`/`hashCode()` represent that rule, or collect into a map keyed by the chosen unique field.

---

## Concurrency & JVM Troubleshooting

### Q67. Two threads try to purchase the last available product simultaneously. How would you prevent overselling?

I would enforce the inventory invariant in the database with an atomic conditional update, for example decrementing quantity only where quantity is greater than zero. The application checks the affected-row count: one means success; zero means no stock was available.

Java `synchronized` is insufficient across multiple application instances. Optimistic or pessimistic database locking are alternatives. For a real order flow, I would create a time-limited reservation and coordinate payment without holding a database lock across a remote call.

> **Remember:** Prevent overselling at the database boundary; Java-level locks do not coordinate multiple application instances.

---

### Q68. You have three threads performing independent tasks. How would you execute them concurrently, collect their results and review the code for thread-safety issues?

I would submit three `Callable` tasks to an appropriately sized `ExecutorService`, retain their `Future` results and collect them with bounded waits. If the tasks are naturally asynchronous, I could use `CompletableFuture` and combine them after completion.

I would review shared mutable state, thread-safe dependencies, executor bounds, exception handling, cancellation and shutdown. Independent tasks should avoid unnecessary shared state, and any shared update must use atomic operations or suitable synchronization.

---

### Q74. How would you troubleshoot an `OutOfMemoryError` in a production application?

I would first stabilize the service and capture evidence: Java Virtual Machine (JVM) logs, heap usage, garbage-collection logs, container limits and the exact `OutOfMemoryError` type. If safe, I would capture a heap dump before restarting.

I would inspect dominator trees, retained sizes and paths to Garbage Collection (GC) Roots to identify unexpected object retention. Then I would fix the leak or allocation pattern, validate under load and add memory alerts and regression tests.

---

### Q76. An application suddenly starts consuming high CPU and memory. How would you identify the root cause?

I would confirm the scope and timeline using host/container metrics, Java Virtual Machine (JVM) metrics, deployment history and request traffic. For Central Processing Unit (CPU), I identify hot processes and threads, then correlate thread IDs with a thread dump or profiler.

For memory, I inspect heap trends, garbage-collection behaviour and heap dumps for retained objects. I also check traffic spikes, expensive loops, large payloads, thread creation and downstream retries before applying a targeted fix.

---

## Spring Core, Spring Boot, Transactions & Async

### Q88. If you manually create `new EmployeeService()`, will Spring inject its `@Autowired EmployeeRepository`? If not, how can you inject a Spring-managed dependency into that instance?

No. An object created with `new` is not managed by Spring, so dependency injection, lifecycle callbacks and proxy-based features do not run for it.

Prefer obtaining `EmployeeService` from the `ApplicationContext` or injecting it into the caller. If manual construction is unavoidable, pass dependencies through its constructor explicitly.

---

### Q98. How do you upload and process a file through a Spring Boot REST endpoint?

I expose a multipart endpoint using `MultipartFile`, validate size, content type and file signature, and generate a safe server-side name rather than trusting the client filename. I enforce authorization and storage limits.

For large files, I stream to durable storage and process asynchronously instead of loading everything into heap. I track processing status and clean up failed or abandoned uploads.

---

### Q102. Why might `@Transactional` not work when one method calls another method within the same class?

In proxy-based transaction management, Spring intercepts calls that pass through the proxy. A call such as `this.innerMethod()` is self-invocation and bypasses that interception, so the inner annotation may not apply independently.

I move the transactional operation to another Spring bean or redesign the transaction boundary at the externally invoked method. I also verify proxy type, method visibility and transaction-manager configuration.

---

### Q103. How do you handle database rollback when multiple operations fail?

I place related database changes within one transaction so a failure rolls back the unit of work. I let exceptions propagate or configure rollback rules correctly, and avoid swallowing exceptions without marking rollback-only.

A local transaction cannot undo external side effects such as a payment or message already sent. For distributed workflows I use an outbox, idempotent processing and Saga compensations.

---

### Q105. Why does `@Async` sometimes not work when called from the same class? How would you troubleshoot it?

A same-class call such as `this.sendEmail()` bypasses the Spring proxy, so the `@Async` interceptor is not invoked and execution remains on the caller thread.

I verify async support, Spring bean management, proxy crossing and executor configuration. I commonly move the async operation into a separate bean and log the executing thread name during testing.

> **Remember:** Self-invocation bypasses Spring's proxy; invoke the asynchronous method through another Spring-managed bean.

---

### Q109. How do you implement scheduled jobs in Spring Boot, such as sending emails every night at 12 AM? How do you prevent duplicate execution across multiple instances?

I enable scheduling and define a cron expression such as `0 0 0 * * *` with the intended timezone. I make the job idempotent, track progress and handle partial failures so retries do not send duplicate emails.

With multiple instances, `@Scheduled` runs on each instance unless coordinated. I use a distributed scheduler/lock such as ShedLock or a database lease, and persist execution state for recovery and audit.

---

### Q110. Redis response time increases and upstream API latency also increases. How would you investigate and resolve the issue?

I compare Redis command latency, connection-pool wait, network latency, Central Processing Unit (CPU), memory, evictions and slow-log data with upstream traces. I check hot keys, large payloads and excessive client retries.

I mitigate with bounded timeouts, safe fallback, traffic shaping and evidence-based pool tuning. Then I fix expensive commands, hot-key design, network or capacity issues and add latency/hit-rate alerts.

---

## Databases, Redis & MongoDB

### Q119. How do you identify duplicate records, and how do you find records present in one table but missing in another?

To find duplicates, group by the business key and use `HAVING COUNT(*) > 1`. To inspect full duplicate rows, join that grouped result back to the source or use `ROW_NUMBER()`.

To find rows missing from another table, use `NOT EXISTS` or `LEFT JOIN` followed by a `NULL` check on the right-side key. `NOT EXISTS` avoids some `NULL` pitfalls associated with `NOT IN`.

---

### Q122. A SQL query that was previously fast suddenly becomes slow in production. How would you investigate its execution plan, indexes and bottlenecks?

I compare the current plan with a known good plan and inspect actual versus estimated rows, scans, joins, sorts, waits and lock contention. I check data growth, parameter changes, stale statistics, index changes and deployments.

I use database-specific `EXPLAIN` tools and query metrics, test a targeted index or rewrite against representative data, and validate write overhead and concurrency impact before deployment.

---

### Q135. How do you implement an employee cache using `empId` as the key without Redis?

For one application instance, I can use `ConcurrentHashMap` as an in-memory cache keyed by employee ID. On a miss, the service loads the employee from the repository and stores the result.

I define expiry, maximum size and invalidation on updates/deletes; otherwise stale entries and memory growth become problems. This cache is local to one Java Virtual Machine (JVM), not shared across instances.

---

### Q140. MongoDB becomes unavailable while MySQL is still working. How should the application behave, recover and reconcile inconsistent data?

I identify which capabilities depend on MongoDB and whether MySQL is authoritative for the affected business data. Critical operations continue only if they remain correct without MongoDB; otherwise I fail safely rather than silently losing writes.

I queue recoverable work durably, retry with backoff and rebuild derived MongoDB data from the source of truth or event log. I reconcile by stable IDs and make reprocessing idempotent.

---

## Kafka & Distributed Systems

### Q147. What happens when a Kafka broker fails? How do you prevent producer-side message loss using acknowledgements, replication, retries and idempotence?

If a broker hosting a partition leader fails, Kafka can elect an eligible in-sync replica as the new leader when replication is configured correctly. Replication factor and minimum in-sync replicas determine durability/availability trade-offs.

I use `acks=all`, suitable `min.insync.replicas`, producer retries and idempotence. These reduce loss and retry duplicates within producer guarantees, but do not solve database-to-Kafka dual writes or business-level duplicates.

> **Remember:** Replication, acknowledgements, producer idempotence and an Outbox solve different reliability failure modes.

---

### Q149. What happens if a Kafka consumer crashes after processing a message but before committing the offset? How do you prevent duplicate processing?

The message may be delivered again because its offset was not committed, even though the business operation already happened. This is normal at-least-once behaviour and must be expected.

I make the consumer idempotent using a stable event ID and a database uniqueness/processed-event record in the same transaction as the business update. I commit offsets only after successful processing according to the chosen acknowledgement strategy.

---

### Q150. Your Kafka producer is working correctly, but consumers have stopped processing messages. How would you troubleshoot the issue?

I inspect consumer-group state, lag, partition assignments, rebalance logs, consumer errors, thread health and downstream dependencies. I verify brokers, topic ACLs, serialization/deserialization and whether consumers are blocked on database or external calls.

I restore the consumer safely, correct the root cause and monitor lag reduction. I avoid blindly resetting offsets because that can skip or repeat business events.

---

### Q166. A third-party payment service becomes slow or unavailable. How would you prevent thread exhaustion, duplicate requests and cascading failures?

I configure strict connection and response timeouts, bounded concurrency, a circuit breaker and limited retries with backoff only for safe/idempotent operations. Bulkheads prevent payment calls from consuming all application threads.

I use an idempotency key and persist payment state so timeouts are treated as uncertain outcomes, not automatic failures. I reconcile with provider status/callbacks and degrade the checkout flow safely while monitoring dependency health.

---

## E-commerce Order Lifecycle Scenarios

### Q174. What happens if stock is unavailable or Inventory Service fails during order creation?

If stock is unavailable, the reservation fails and the order is not confirmed as purchasable; the Application Programming Interface (API) returns a clear out-of-stock result or offers alternatives. If Inventory Service is unavailable, I fail safely rather than assuming stock exists.

I use a timeout and circuit breaker, persist checkout state where appropriate and allow retry when service recovers. A pending order must not be charged until inventory has been safely reserved.

---

### Q175. Two customers attempt to purchase the last available item simultaneously. Explain the database locking and Java-level implementation required to prevent overselling.

I prefer an atomic conditional Structured Query Language (SQL) update: decrement quantity only where `product_id` matches and `quantity > 0`, then inspect the affected-row count. The database serializes the conflicting updates so only one request can claim the last unit.

Optimistic locking with a version column or pessimistic row locking are alternatives. Java `synchronized` cannot coordinate separate Java Virtual Machine (JVM) instances. I keep database transactions short and use reservations plus Saga coordination around payment.

> **Remember:** Use an atomic conditional stock update or database locking; reserve inventory before payment confirmation.

---

### Q177. What happens if Payment Service fails after inventory has been reserved? How do you compensate?

The order remains in a pending-payment state while the payment outcome is determined. If payment definitively fails or times out beyond the allowed window, the Saga releases the inventory reservation and marks the order failed or cancelled.

If the payment result is uncertain, I query/reconcile with the provider before releasing stock or retrying a charge. Compensation and state transitions must be idempotent and auditable.

---

### Q178. Payment succeeds, but Order Service crashes before confirming the order. How would you recover the order without charging the customer twice?

I persist payment attempts and provider transaction identifiers, and make the payment operation idempotent with a stable key. A successful provider callback or reconciliation job can identify the payment even if Order Service crashed before updating the order.

A durable event/outbox and retryable state machine complete the order transition. Recovery checks existing payment state before attempting another charge and reconciles orphaned successful payments.

> **Remember:** Treat provider callbacks and payment records as durable facts; reconcile before attempting another charge.

---

### Q179. Should Notification Service failure roll back a successful order? How would you ensure reliable asynchronous notifications?

No. Notification delivery is not normally part of the transaction that confirms an order, so an email/SMS outage should not undo a successful purchase.

I publish a durable `OrderConfirmed` event through an outbox and let Notification Service retry delivery with backoff and a dead-letter path. Notifications should be idempotent and their delivery status observable.

---

### Q180. A customer makes a payment while Order Service is unavailable, or a payment callback arrives before the order transaction commits. How would you handle both scenarios?

For Order Service downtime, the payment workflow should not create an uncorrelated charge: the payment request references a durable order/checkout identifier, and callbacks are stored for later reconciliation. I use idempotency and provider transaction IDs.

For an early callback, I persist the callback in a durable inbox or retry processing until the order exists/commits. A reconciliation process resolves unmatched callbacks and transitions the order safely without duplicate charging.

---

## Security, Docker, Kubernetes & CI/CD

### Q185. How is a user's session maintained in a stateless REST application? If a user duplicates a browser tab, how can both remain authenticated?

In a stateless Application Programming Interface (API), each request carries authentication credentials, commonly an access token in an `Authorization` header or a secure cookie. The server validates the credential rather than relying on an in-memory Hypertext Transfer Protocol (HTTP) session on one instance.

Duplicated tabs can both use the same valid credential, subject to expiry and browser storage/cookie rules. I protect tokens from script access where possible, use secure cookie attributes when cookies are used, and implement refresh/revocation safely.

---

### Q195. What is `CrashLoopBackOff`? How would you troubleshoot a Pod that repeatedly restarts?

`CrashLoopBackOff` means Kubernetes repeatedly tries to restart a container that exits or fails its startup checks, applying increasing backoff delays. It describes restart behaviour, not the root cause.

I inspect `kubectl describe pod`, current and previous container logs, exit codes, events, probes, configuration, secrets, resource limits and image entrypoint. I fix the underlying startup failure and verify readiness before restoring traffic.

---

### Q198. All CI/CD pipeline stages have passed, but production deployment fails. What could be the reasons, and how would you troubleshoot and roll back?

A successful build does not guarantee runtime compatibility. Causes include wrong environment configuration, missing secrets, image pull errors, resource limits, failed health probes, database migration incompatibility, network policy or dependency failure.

I inspect deployment events, Pod logs, rollout status and recent changes, then stop or roll back to the last known-good immutable image if customer impact warrants it. I verify health and data compatibility before retrying.

---

## Production Engineering & Advanced Scenarios

### Q205. An API is failing while the application appears healthy. How would you troubleshoot the issue as a new joiner?

I confirm the affected endpoint, users, time window and business impact, then reproduce safely and trace a request using its correlation ID. I compare healthy endpoints and instances and inspect recent releases, configuration and downstream dependencies.

I ask the service owner for context, preserve evidence and follow the incident runbook. I avoid risky production changes without approval, communicate findings and escalate with concrete logs, metrics and reproduction steps.

---

### Q206. Redis latency, database response time and upstream API latency have all increased. How would you identify the actual bottleneck?

I use distributed traces and time-aligned metrics to determine which span became slow first, rather than assuming all elevated components are root causes. I compare request paths, Redis pool wait/command latency, database waits and downstream timing.

I inspect saturation, queueing and retries because one slow dependency can make others appear slow. I isolate with controlled tests and mitigate the earliest bottleneck while checking for feedback loops.

---

### Q207. A production application experiences high CPU usage, memory consumption and slow response times. Explain your complete troubleshooting approach.

I establish impact and timeline, check host/container Central Processing Unit (CPU) and memory, request rate, latency and recent changes. For CPU I identify hot processes/threads and capture thread dumps or profiles; for memory I inspect heap trends, Garbage Collection (GC) logs and heap dumps.

I check database/cache/downstream latency, pool saturation, thread growth and retry storms. I mitigate safely, verify recovery, identify root cause and add tests, capacity changes, alerts and a post-incident review.

---

### Q208. A Kafka consumer, database or microservice fails in production. How would you handle the incident, prioritize recovery, perform Root Cause Analysis (RCA) and prevent recurrence?

I assess severity by customer/business impact, scope and data risk, then follow the incident process: acknowledge, communicate, assign roles, preserve evidence and restore critical service safely. I use runbooks and escalate to service owners as needed.

After mitigation, I perform a timeline-based Root Cause Analysis (RCA) using logs, metrics, traces and deployment history. I document contributing factors, corrective actions, owners and due dates, then add monitoring, resilience tests and recovery drills.

---

### Q217. A file contains one billion temperature records. How would you calculate minimum, maximum and average without loading the entire file into memory?

I process the file as a stream using buffered I/O, maintaining an aggregation per station: count, sum, minimum and maximum. Memory then depends mainly on the number of distinct stations, not the number of rows.

For very high cardinality, I use bounded partitions or external aggregation. I handle malformed records, numeric precision, encoding and overflow, and compute the average as sum divided by count after processing.

> **Remember:** Stream the file and keep running aggregates; memory should scale with distinct keys, not total rows.

---

### Q219. How would you implement real-time dashboard updates using Spring Boot WebSockets? How would you scale connections across multiple application instances?

I configure a WebSocket endpoint and authenticate the handshake, then use a messaging model such as STOMP to publish dashboard updates to authorized destinations. Backend events update the relevant projection and are pushed to connected clients.

For multiple instances, I use a shared broker or message bus so an event received by one instance can reach clients connected to others. I plan sticky-session needs, heartbeats, backpressure, reconnects, authorization and connection limits.

> **Remember:** Use a shared broker for cross-instance fan-out and secure, bounded WebSocket connections.

---

### Q220. Your team wants to improve an existing product or solve a major organizational problem. How would you identify the problem, design the solution, estimate its impact and implement it?

I start with user and stakeholder discovery, operational data and workflow observation to define the actual problem rather than jumping to a technology. I quantify baseline impact using measures such as time, cost, error rate, adoption or customer effort.

I compare solution options, estimate effort and risk, define success metrics and deliver a small validated increment. I instrument the result, gather feedback, iterate and communicate outcomes against the baseline.
