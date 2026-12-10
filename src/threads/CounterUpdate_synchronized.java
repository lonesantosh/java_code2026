package threads;

class Counter2 {
    int count = 0;
    public synchronized void increment() {
        count++;
    }
}
public class CounterUpdate_synchronized {
    static void main(String[] args) throws Exception{
        Counter2 c = new Counter2();
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 2000; i++) {
                c.increment();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 2000; i++) {
                c.increment();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Count: " + c.count);
    }
}
