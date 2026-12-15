package MultiThreading.Practice;

class Printer {
    private int num = 1;
    private final int MAX = 10;

    public synchronized void printOdd() throws InterruptedException {
        while (num <= MAX) {
            // 'if' ki jagah 'while' use karna best practice hai
            while (num % 2 == 0) {
                wait();
            }
            // Dobara check karein ki num MAX se bada toh nahi ho gaya
            if (num <= MAX) {
                System.out.println(Thread.currentThread().getName() + " : " + num);
                num++;
                notify();
            }
        }
    }

    public synchronized void printEven() throws InterruptedException {
        while (num <= MAX) {
            while (num % 2 != 0) {
                wait();
            }
            if (num <= MAX) {
                System.out.println(Thread.currentThread().getName() + " : " + num);
                num++;
                notify();
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Printer printer = new Printer();

        Thread t1 = new Thread(() -> {
            try {
                printer.printOdd();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Odd-Thread");

        Thread t2 = new Thread(() -> {
            try {
                printer.printEven();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Even-Thread");

        t1.start();
        t2.start();
    }
}
