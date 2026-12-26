package multithreading.printnumbers;

import org.junit.jupiter.api.Test;

public class OddEvenPrinterTest {

    @Test
    void oddEvenPrinter() throws InterruptedException {
        OddEvenPrinter printer = new OddEvenPrinter();
        Thread thread1 = new Thread(() -> printer.printEven());
        Thread thread2 = new Thread(() -> printer.printOdd());


        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();
    }
}
