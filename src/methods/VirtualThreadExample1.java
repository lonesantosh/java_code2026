package methods;

public class VirtualThreadExample1 {
    static void main(String[] args) throws Exception {

        Thread t1=Thread.ofVirtual().name("My-virtual-Thread")
                .start(()->{
               for (int i=1;i<=100;i++){
                    int taskID=i;
                    System.out.println("Task: "+taskID+" -Thread "+Thread.currentThread());
                }
                });
        t1.join();
    }
}
