package memory;

public class VisibilityProblem {

    // 'volatile' keyword nahi lagaya hai, isliye visibility problem hogi
    private static boolean stopRequested = false;

    public static void main(String[] args) throws InterruptedException {

        // Thread 1: Yeh loop chalata rahega jab tak stopRequested true na ho jaye
        Thread workerThread = new Thread(() -> {
            System.out.println("Worker thread shuru ho gaya...");
            int count = 0;
            while (!stopRequested) {
                count++;
                // Dhyan rahe: Yahan System.out.println() mat lagana,
                // kyunki println() mein synchronized block hota hai jo memory refresh kar deta hai.
            }
            System.out.println("Worker thread ruk gaya! Count: " + count);
        });

        workerThread.start();

        // Main thread ko 1 second ke liye sulana (sleep)
        Thread.sleep(1000);

        // Main thread flag ko true kar raha hai
        System.out.println("Main thread: stopRequested ko true kar raha hoon...");
        stopRequested = true;
    }
}
