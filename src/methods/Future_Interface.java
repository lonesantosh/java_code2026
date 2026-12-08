package methods;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Future_Interface {
    static void main(String[] args) throws Exception{

        ExecutorService executor= Executors.newSingleThreadExecutor();

        Future<Integer> future=executor.submit(()->{
           Thread.sleep(2000);
           return 10*5;
        });
        Integer result= future.get();
        System.out.println(result);
        executor.shutdown();
    }
}
