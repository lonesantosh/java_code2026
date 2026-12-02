package threads;

public class DeadLockAvoid {
    static void main(String[] args) {

        final String resource1="printer";
        final String resource2="Scanner";
        // to avoid Deadlock use resources out side
        Thread t1=new Thread(()->{

            synchronized (resource1) {
                System.out.println("Thread 1 locked resource to avoid deadlock");
                try {
                    Thread.sleep(100);
                } catch (Exception e) {
                    // TODO: handle exception
                }

            }
            synchronized (resource2) {
                System.out.println("Thread 1 locked resource 2");
                try {
                    Thread.sleep(100);
                } catch (Exception e) {

                }
            }
        });

        Thread t2=new Thread(()->{
            synchronized (resource2) {
                System.out.println("Thread 2 locked resource 2 to avoid deadlock ");
                try {
                    Thread.sleep(100);
                } catch (Exception e) {

                }
            }

            synchronized (resource1) {
                System.out.println("Thread 2 locked resource 1255");
                try {
                    Thread.sleep(100);
                } catch (Exception e) {

                }
            }
        });

        t1.start();
        t2.start();
    }
}
