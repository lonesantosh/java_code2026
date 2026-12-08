package methods;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class VirtualThreadExample2 {
    static void main(String[] args) throws Exception{

        try(ExecutorService exe= Executors.newVirtualThreadPerTaskExecutor()){
for (int i=1;i<=10000;i++){
    int taskID=i;
    System.out.println("Task :"+taskID+" -Thread"+Thread.currentThread());
}
        }
    }
}
