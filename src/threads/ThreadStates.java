package threads;

public class ThreadStates {
    static void main(String[] args) {

        Thread t1=new Thread(new MyRunnable());

        System.out.println("Thread state :"+t1.getState());
        t1.start();
        System.out.println("Thread state :"+t1.getState());

        try {
            t1.join();
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        System.out.println("Thread state :"+t1.getState());
    }
}
