package multithreading.printnumbers;

public class OddEvenPrinter {

    int num = 0;
    int MAX = 100;

    synchronized void printOdd() {
        while (num <= MAX) {
            while (num <= MAX && num % 2 == 0) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }

            if (num <= MAX) {
                System.out.println(Thread.currentThread().getName() + " : " + num);
                num++;
                notifyAll();
            }
        }

    }

    synchronized void printEven() {
        while (num <= MAX) {
            while (num <= MAX && num % 2 != 0) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }

            if (num <= MAX) {
                System.out.println(Thread.currentThread().getName() + " : " + num);
                num++;
                notifyAll();
            }
        }
    }

}
