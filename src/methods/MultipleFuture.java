package methods;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class MultipleFuture {
    static void main(String[] args) throws Exception{

        ExecutorService ss= Executors.newFixedThreadPool(3);
        Future<Integer> f1=ss.submit(()->10);
        Future<Integer> f2=ss.submit(()->20);
        Future<Integer> f3=ss.submit(()->30);

        System.out.println(f1.get());
        System.out.println(f2.get());
        System.out.println(f3.get());
        ss.shutdown();
    }
}
