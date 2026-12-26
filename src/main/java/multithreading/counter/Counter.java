package multithreading.counter;

public class Counter {

    int count;
    public Counter(){
        this.count = 0;
    }

    synchronized public void increment(){
        count++;
    }

    public int get(){
        return count;
    }
}
