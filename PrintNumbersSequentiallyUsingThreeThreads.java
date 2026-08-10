package practise.leetCode;

class Print3Nos {
    static int turn = 1;
    static int number = 1;
    static int MAX = 10;

    public synchronized void thread1() {
        try {
            while (number <= MAX) {
                while (turn != 1) {
                    wait();
                }
                if (number < MAX) {
                    System.out.println("Thread-1 :: " + number++);
                    turn = 2;
                    notifyAll();
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

    }
    public synchronized void thread2() {
        try {
            while (number < MAX) {
                while (turn != 2) {
                    wait();
                }
                if (number < MAX) {
                    System.out.println("Thread-2 :: " + number++);
                    turn = 3;
                    notifyAll();
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    public synchronized void thread3() {
        try {
            while (number < MAX) {
                while (turn != 3) {
                    wait();
                }
                if (number < MAX) {
                    System.out.println("Thread-3 :: " + number++);
                    turn = 1;
                    notifyAll();
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

public class PrintNumbersSequentiallyUsingThreeThreads {
    public static void main(String[] args) {
        Print3Nos print3Nos = new Print3Nos();
        Thread thr1 =  new Thread(print3Nos :: thread1);
        Thread thr2 =  new Thread(print3Nos :: thread2);
        Thread thr3 =  new Thread(print3Nos :: thread3);

        thr1.start();
        thr2.start();
        thr3.start();
    }
}
