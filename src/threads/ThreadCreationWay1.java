package threads;

public class ThreadCreationWay1 {
    static void main(String[] args) {
        MyThread1 tt = new MyThread1("Santosh");
        tt.start();
        for (int i = 0; i <= 20; i++) {
            // System.out.println("hello");
            System.out.println(Thread.currentThread().getName());
        }
    }
}
