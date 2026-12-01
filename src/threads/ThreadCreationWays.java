package threads;


class MyThread extends Thread{

    @Override
    public void run() {
        for(int i=1;i<10;i++) {
            System.out.println("hello");
        }
    }
}

class MyRunnable implements Runnable{

    @Override
    public void run() {
        for(int i=1;i<10;i++) {
            System.out.println("welcome");
        }
    }
}
public class ThreadCreationWays {
    static void main(String[] args) {
/*
		 when thread is created by extending Thread class to start thread use t1.start()
		 when class is implementing runnable interface
		 then 1st create Thread class obj and pass runnable class object into thread constructor and call start method

		 */

        MyThread t1=new MyThread();
        t1.start();

        MyRunnable d1=new MyRunnable();
        Thread tt1=new Thread(d1);
        tt1.start();
    }
}
