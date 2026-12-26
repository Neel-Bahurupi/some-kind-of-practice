package multithreading.counter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CounterTest {

    @Test
    void concurrentIncrementsAreThreadSafe() throws InterruptedException {
        Counter counter = new Counter();

        Thread thread1 = new Thread(()->{
            for(int i=0;i<1000;i++){
                counter.increment();
            }
        });

        Thread thread2 = new Thread(()->{
            for(int i=0;i<1000;i++){
                counter.increment();
            }
        });

        Thread thread3 = new Thread(()->{
            for(int i=0;i<1000;i++){
                counter.increment();
            }
        });

        thread1.start();
        thread2.start();
        thread3.start();

        thread1.join();
        thread2.join();
        thread3.join();

        assertEquals(3000, counter.get());
    }

    @Test
    void concurrentIncrementCounterWithAtomicVariable() throws InterruptedException{
        CounterUsingAtomicVariable counter = new CounterUsingAtomicVariable();

        Thread thread1 = new Thread(()->{
            for(int i=0;i<1000;i++){
                counter.increment();
            }
        });

        Thread thread2 = new Thread(()->{
            for(int i=0;i<1000;i++){
                counter.increment();
            }
        });

        Thread thread3 = new Thread(()->{
            for(int i=0;i<1000;i++){
                counter.increment();
            }
        });

        thread1.start();
        thread2.start();
        thread3.start();

        thread1.join();
        thread2.join();
        thread3.join();

        assertEquals(3000, counter.get());
    }
}
