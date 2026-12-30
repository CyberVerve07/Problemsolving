package MultiThreading;

import java.util.List;
import java.util.concurrent.*;

/**
 * Executor Framework - All Important Methods (Short Practice + Interview Concepts)
 *
 * Hierarchy: Executor -> ExecutorService -> ScheduledExecutorService
 * Best Impl: ThreadPoolExecutor (prefer over Executors factory for bounded queues!)
 */
public class ExecutorFrameworkAllMethods {

    public static void main(String[] args) throws Exception {
        // 1. Custom ThreadPoolExecutor (Interview fav: avoids unbounded queue OOM)
        // Order: core threads -> queue fills -> grow to maxPoolSize -> RejectedExecutionHandler
        ThreadPoolExecutor pool = new ThreadPoolExecutor(
                2,                      // corePoolSize
                4,                      // maximumPoolSize
                30, TimeUnit.SECONDS,   // keepAliveTime for extra threads
                new ArrayBlockingQueue<>(4), // bounded queue (prevents OOM!)
                new ThreadPoolExecutor.CallerRunsPolicy() // backpressure when full
        );

        // 2. execute(Runnable) -> fire-and-forget, no return value, uncaught exception crashes thread
        pool.execute(() -> System.out.println("execute(): running on " + Thread.currentThread().getName()));

        // 3. submit() overloads -> returns Future (catches exceptions inside Future.get())
        Future<?> fRunnable = pool.submit(() -> System.out.println("submit(Runnable) done"));
        Future<String> fWithResult = pool.submit(() -> System.out.println("submit(Runnable, T)"), "OK");
        Future<Integer> fCallable = pool.submit(() -> 10 + 20);

        // Future methods: get(), get(timeout), isDone(), cancel(), isCancelled()
        System.out.println("submit(Runnable) get: " + fRunnable.get());           // null
        System.out.println("submit(Runnable, T) get: " + fWithResult.get());      // OK
        System.out.println("submit(Callable) get: " + fCallable.get(2, TimeUnit.SECONDS)); // 30
        System.out.println("isDone: " + fCallable.isDone());                      // true

        // 4. invokeAll() -> runs all tasks, blocks until ALL finish (or timeout cancels pending)
        List<Callable<String>> tasks = List.of(
                () -> { Thread.sleep(200); return "Fast"; },
                () -> { Thread.sleep(500); return "Slow"; }
        );
        List<Future<String>> allResults = pool.invokeAll(tasks, 2, TimeUnit.SECONDS);
        for (Future<String> f : allResults) {
            System.out.println("invokeAll(): " + (f.isCancelled() ? "CANCELLED" : f.get()));
        }

        // 5. invokeAny() -> returns FIRST successful result, cancels remaining tasks
        String first = pool.invokeAny(tasks, 2, TimeUnit.SECONDS);
        System.out.println("invokeAny(): " + first); // Fast

        // 6. Future.cancel(true) -> interrupts running task if mayInterruptIfRunning = true
        Future<String> slow = pool.submit(() -> {
            Thread.sleep(5000);
            return "Never";
        });
        boolean cancelled = slow.cancel(true);
        System.out.println("cancel(): " + cancelled + ", isCancelled(): " + slow.isCancelled());

        // Pool monitoring getters (useful in production metrics)
        System.out.println("Active: " + pool.getActiveCount()
                + ", Completed: " + pool.getCompletedTaskCount()
                + ", QueueSize: " + pool.getQueue().size());

        // 7. ScheduledExecutorService: schedule, scheduleAtFixedRate, scheduleWithFixedDelay
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

        // One-time delayed task
        scheduler.schedule(() -> System.out.println("schedule(): ran after 300ms"), 300, TimeUnit.MILLISECONDS);

        // FixedRate: measures from START of previous task (can pile up if task > period)
        ScheduledFuture<?> rateTask = scheduler.scheduleAtFixedRate(
                () -> System.out.println("fixedRate tick"), 100, 400, TimeUnit.MILLISECONDS);

        // FixedDelay: waits delay AFTER previous task FINISHES (safer for variable I/O work)
        ScheduledFuture<?> delayTask = scheduler.scheduleWithFixedDelay(
                () -> System.out.println("fixedDelay tick"), 100, 400, TimeUnit.MILLISECONDS);

        Thread.sleep(1000);
        rateTask.cancel(false);
        delayTask.cancel(false);

        // 8. Proper shutdown pattern (shutdown -> awaitTermination -> shutdownNow fallback)
        shutdownGracefully(pool);
        shutdownGracefully(scheduler);
    }

    static void shutdownGracefully(ExecutorService es) {
        es.shutdown(); // stops accepting new tasks, finishes running/queued tasks
        try {
            if (!es.awaitTermination(3, TimeUnit.SECONDS)) {
                es.shutdownNow(); // interrupts active tasks, returns waiting list
            }
        } catch (InterruptedException e) {
            es.shutdownNow();
            Thread.currentThread().interrupt(); // restore interrupt flag (best practice)
        }
        System.out.println("isShutdown=" + es.isShutdown() + ", isTerminated=" + es.isTerminated());
    }
}
