package multithreading.producerconsumer;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class ProducerConsumerUsingBlockingQueue {

    private final BlockingQueue<Integer> bq;
    final Object logLock = new Object();

    public ProducerConsumerUsingBlockingQueue(int capacity) {
        bq = new ArrayBlockingQueue<>(capacity);
    }

    void produce(int data) {
        try {
            bq.put(data);
            synchronized (logLock) {
                System.out.println("Data produced: " + data);
            }

        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
    }

    void consume() {
        try {
            int data = bq.take();
            synchronized (logLock) {
                System.out.println("Data consumed: " + data);
            }
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
    }

}
