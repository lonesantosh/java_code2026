package methods;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapExample1 {
    static void main(String[] args) throws Exception{

        Map<Integer,Integer> map= new ConcurrentHashMap<>();

        Runnable task=()->{
            for (int i=1;i<=500;i++){
                map.put(i,i);
            }
            System.out.println(Thread.currentThread().getName()+" Completed");
        };

        Thread t1=new Thread(task, "Thread-1");
        Thread t2=new Thread(task, "Thread-2");
        Thread t3=new Thread(task, "Thread-3");

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();
        System.out.println("Map size: "+map.size());
    }
}
