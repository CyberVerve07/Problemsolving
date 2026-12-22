package MultiThreading.threadpoolexecutor;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Problem2 {
    //So in Executarframework

    static void main() {

        ExecutorService service= Executors.newFixedThreadPool(3);


        //Now using the for each
        for (int i=1;i<=10;i++){

            int taskid=1;


             service.execute(()->{
                     System.out.println("Task is "+taskid+"performed by"+Thread.currentThread().getName());
        });


    }
        }
    }

