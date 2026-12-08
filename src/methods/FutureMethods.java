package methods;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class FutureMethods {
    static void main(String[] args) throws Exception {

        ExecutorService ss= Executors.newSingleThreadExecutor();

        Future<Integer> task=ss.submit(()->{
           Thread.sleep(3000);
           return 10*5;
        });

//        while (!task.isDone()){
//            System.out.println("Calculation is in-progress..");
//            Thread.sleep(1000);
//        }
        System.out.println("Tak done? "+task.isDone());
        System.out.println("Cancel: "+task.isCancelled());
        task.cancel(true);
        System.out.println("Cancel: "+task.isCancelled());
        System.out.println("Result is : "+task.get());
        System.out.println("Task done? "+task.isDone());
        ss.shutdown();
    }
}
