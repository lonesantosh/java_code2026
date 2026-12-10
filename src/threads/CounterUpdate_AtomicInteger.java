package threads;

import java.util.concurrent.atomic.AtomicInteger;

class Counter3 {
    AtomicInteger count = new AtomicInteger(0);
    public void increment() {
        count.incrementAndGet();
    }
}
public class CounterUpdate_AtomicInteger {
    static void main(String[] args) throws Exception{
        Counter c = new Counter();
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 3000; i++) {
                c.increment();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 3000; i++) {
                c.increment();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Count: " + c.count.get());
    }
}
