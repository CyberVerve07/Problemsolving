package MultiThreading.Practice;

class Printer {


        private int num = 1;
        public  synchronized void printOdd () throws InterruptedException {
            while (num <= 10) {
                if (num % 2 == 0) wait();
                else {
                    System.out.println(Thread.currentThread().getName() + " : " + num);
                    num++;
                    notify();
                }
            }
        }
        public synchronized void printEven () throws InterruptedException {
            while (num <= 10) {
                if (num % 2 != 0) wait();
                else {
                    System.out.println(Thread.currentThread().getName() + " : " + num);
                    num++;
                    notify();
                }
            }
        }
    }

// Main - Thread 1 calls printOdd(), Thread 2 calls printEven()