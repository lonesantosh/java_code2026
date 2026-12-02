package threads;

public class DeadLockExample {
    static void main(String[] args) {

        final String resource1="printer";
        final String resource2="Scanner";

        Thread t1=new Thread( ()->{

            synchronized (resource1) {
                System.out.println("Thread 1 blocked resource 1");

                try {
                    Thread.sleep(2000);
                } catch (Exception e) {

                }
                synchronized (resource2) {
                    System.out.println("Thread 2 blocked resource 2");
                }
            }
        });

        Thread t2=new Thread(()->{
            synchronized (resource2) {
                System.out.println("Thread t2 blocked resource 2");
                try {
                    Thread.sleep(2000);
                } catch (Exception e) {

                }
                synchronized (resource1) {
                    System.out.println("Thread 2 blocked resource 2");
                }
            }
        });
        t1.start();
        t2.start();
    }
}
