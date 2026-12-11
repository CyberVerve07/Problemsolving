package MultiThreading.Practice;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class Demo2 {
    static void main() throws ExecutionException, InterruptedException {
        //SO the Completable future is used  for the async Programming
        // In jaa 8 it allows us to run a task in background without the blocking main tread ,
        // We can chain the multiple ask, combine the result of two future

         //So the Completable future  is introduced in java 8 it is used to achieve the  async programming
        //it  allow us to run a task without blocking the main thread, and also
        //We can chain the multiple-task combine the result of two futures
        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> "Hello")
                .thenApply(s -> s + " World")
                .exceptionally(ex -> "Fallback");

        System.out.println(future.get()); // Output: Hello World

    }
}
