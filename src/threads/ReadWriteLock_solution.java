package threads;

import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

class SharedData {

    private int value = 100;
    private final ReadWriteLock lock = new ReentrantReadWriteLock();
    // Multiple threads can read simultaneously
    public int read() {
        lock.readLock().lock();
        try {
            System.out.println( Thread.currentThread().getName() + " is reading: " + value);
            Thread.sleep(1000);
            return value;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return -1;
        } finally {
            lock.readLock().unlock();
        }
    }
    // Only one thread can write at a time
    public void write(int newValue) {
        lock.writeLock().lock();
        try {
            System.out.println(Thread.currentThread().getName()+ " is writing...");
            Thread.sleep(2000);
            value = newValue;
            System.out.println("Updated value: " + value);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            lock.writeLock().unlock();
        }
    }
}
public class ReadWriteLock_solution {

    static void main(String[] args) {
        SharedData data = new SharedData();
        Thread t1 = new Thread(() -> data.read(), "Reader-1");
        Thread t2 = new Thread(() -> data.read(), "Reader-2");
        Thread t3 = new Thread(() -> data.write(500), "Writer-1");
        Thread t4 = new Thread(() -> data.write(1000), "Writer-2");

        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}
