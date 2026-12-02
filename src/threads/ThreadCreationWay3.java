package threads;

public class ThreadCreationWay3 {
    static void main(String[] args) {
        Thread t=new Thread(()->{
            System.out.println("Thread running");
        });

        t.start();
    }
}
