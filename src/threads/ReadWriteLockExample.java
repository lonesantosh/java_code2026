package threads;

class SharedData1 {
    private int value = 100;
    public int read() {
        System.out.println(Thread.currentThread().getName()+ " reading: " + value);
        return value;
    }
    public void write(int value) {
        System.out.println(Thread.currentThread().getName() + " writing: " + value);
        this.value = value;
    }
}
public class ReadWriteLockExample {
    static void main(String[] args){
        SharedData1 data = new SharedData1();
        Thread t1 = new Thread(() -> data.read(), "Reader-1");
        Thread t2 = new Thread(() -> data.read(), "Reader-2");
        Thread t3 = new Thread(() -> data.write(500), "Writer-1");

        t1.start();
        t2.start();
        t3.start();
    }
}
