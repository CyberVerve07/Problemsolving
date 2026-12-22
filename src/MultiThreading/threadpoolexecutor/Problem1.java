package MultiThreading.threadpoolexecutor;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Problem1 {
    static void main() {

ExecutorService executorService= Executors.newFixedThreadPool(2);
//numbers of tasks is 5

        for (int i=1;i<=5;i++) {
            int taskid = 1;


            executorService.execute(() -> {
                System.out.println("Taks" + taskid+"is performed by " + Thread.currentThread().getName());
            });
        }

    }
}
