package methods;

import java.util.concurrent.CompletableFuture;

public class CompletableFutureExample {
    static void main(String[] args) throws Exception {

        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> 10 + 20);
        System.out.println(future.get());

        CompletableFuture<Void> future1 = CompletableFuture.runAsync(
                () -> {
                    System.out.println("Task is running");
                });
        System.out.println(future1.get());// null

        CompletableFuture<Integer> future2 = CompletableFuture.supplyAsync(() -> 15 + 15).thenApply(result -> result * 2);
        System.out.println(future2.get());

        CompletableFuture<Void> future3 = CompletableFuture.supplyAsync(() -> 20 + 20).thenAccept(ss -> System.out.println("Result: " + ss));

        System.out.println("Executes another task after the previous task completes. It does not receive the previous result.");
        CompletableFuture<Void> future4 = CompletableFuture.supplyAsync(
                () -> 11 + 11).thenRun(() -> System.out.println("Task completed"));

        System.out.println("Combines two dependent CompletableFuture operations.");
        CompletableFuture<Integer> future5 = CompletableFuture.supplyAsync(() -> 2 + 3)
                .thenCompose(a -> CompletableFuture.supplyAsync(() -> a * 3));//5*3
        System.out.println(future5.get());

        CompletableFuture<Integer> f1 = CompletableFuture.supplyAsync(() -> 30);
        CompletableFuture<Integer> f2 = CompletableFuture.supplyAsync(() -> 30);
        CompletableFuture<Integer> f3 = f1.thenCombine(f2, (x, y) -> x + y);
        System.out.println(f3.get());

        CompletableFuture<Integer> f4=CompletableFuture.supplyAsync(
                ()->{
int p=10/0;
return p;
                } ).exceptionally(ex->{
                    System.out.println("Exception: "+ex.getMessage());
                    return 0;
        });
        System.out.println("Return return value zero "+f4.get());

        CompletableFuture<Integer> f5=
                CompletableFuture.supplyAsync(()-> 10/0)
                        .handle((result,ex)->{
                            if (ex !=null){
                                return 0;
                            }
                            return result;
                        });
        System.out.println(f5.get());

        CompletableFuture<Integer> f6=
                CompletableFuture.supplyAsync(()-> 25+25)
                        .whenComplete((res,ex)->{
                            System.out.println("Task completed...");
                            if (ex==null){
                                System.out.println("Result is: "+res);
                            }
                        });

    }
}