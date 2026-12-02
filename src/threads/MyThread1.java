package threads;

public class MyThread1 extends Thread{

    //create constructor to change the name of thread
    public MyThread1(String name) {
        super(name);
    }

    @Override
    public void run() {

        for(int i=0;i<=20;i++) {
            //System.out.println("world");
            System.out.println(Thread.currentThread().getName());
        }
    }
}
