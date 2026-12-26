package multithreading.counter;

import java.util.concurrent.atomic.AtomicInteger;

public class CounterUsingAtomicVariable {
    AtomicInteger count;

    public CounterUsingAtomicVariable(){
        this.count = new AtomicInteger(0);
    }

    public void increment(){
        count.getAndIncrement();
    }

    public int get(){
        return count.get();
    }
}
