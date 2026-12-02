package threads;

class MyRunnable1 implements Runnable
{
    @Override
    public void run() {
        for(int i=1;i<=10;i++) {
            //System.out.println(Thread.currentThread().getName());
            try {
                Thread.sleep(i+1000);
            }catch (Exception e) {
                e.printStackTrace();
            }
            System.out.println("Hello");
        }
    }
}
public class ThreadCreationWay2 {
    static void main(String[] args) {
        final Object lock=new Object();
        Thread t=new Thread(new MyRunnable());
        t.start();
//when we add t.join then 1st execute hello thread after that join world thread print like all hello then world
//		try {
//			t.join();
//		} catch (InterruptedException e) {
//
//			e.printStackTrace();
//		}
        for(int i=1;i<=10;i++) {
            try {
                Thread.sleep(1000);
                //lock.wait();
            }
            catch (InterruptedException e) {
                e.getMessage();
            }
            System.out.println("World");
        }
    }
}
