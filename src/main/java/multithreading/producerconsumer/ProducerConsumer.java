package multithreading.producerconsumer;

public class ProducerConsumer {

    int data;
    boolean hasData = false;

    public synchronized void produce(int newData) {
        while (hasData) {
            try {
                wait();
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
        }

        if (!hasData) {
            System.out.println("Data produced: " + newData);
            data = newData;
            hasData = true;
            notifyAll();
        }
    }

    public synchronized void consume() {
        while (!hasData) {
            try {
                wait();
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
        }

        if (hasData) {
            System.out.println("Data consumed: " + data);
            hasData = false;
            notifyAll();
        }
    }

}
