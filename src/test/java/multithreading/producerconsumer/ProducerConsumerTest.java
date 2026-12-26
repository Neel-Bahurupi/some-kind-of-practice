package multithreading.producerconsumer;

import org.junit.jupiter.api.Test;

public class ProducerConsumerTest {

    @Test
    void producerConsumer() throws InterruptedException {

        ProducerConsumer pc = new ProducerConsumer();

        Thread producer = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                pc.produce(i);
            }
        });

        Thread consumer = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                pc.consume();
            }
        });

        producer.start();
        consumer.start();

        producer.join();
        consumer.join();
    }

    @Test
    void producerConsumerBq() throws InterruptedException {

        ProducerConsumerUsingBlockingQueue pc = new ProducerConsumerUsingBlockingQueue(1);

        Thread producer = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                pc.produce(i);
            }
        });

        Thread consumer = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                pc.consume();
            }
        });

        producer.start();
        consumer.start();

        producer.join();
        consumer.join();
    }
}
