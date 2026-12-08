package methods;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Future_Interface1 {
    static void main(String[] args) throws Exception{
        ExecutorService ss= Executors.newSingleThreadExecutor();

        Callable<Integer> task=()->{
          int a=10;
          int b=20;
          return  a+b;
        };
        Future<Integer> future=ss.submit(task);
        Integer result= future.get();
        System.out.println("Result : "+result);
    }
}
