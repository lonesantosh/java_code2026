package methods;

public class VirtualThreadExample {
    static void main(String[] args) {

        for (int i=1;i<=10000000;i++){
            int taskID=i;

            Thread.startVirtualThread(()->{
                System.out.println("Task: "+taskID+" - Thread"+Thread.currentThread());
            });
        }
    }
}
