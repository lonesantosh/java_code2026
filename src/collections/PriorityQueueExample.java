package collections;

import java.util.Comparator;
import java.util.PriorityQueue;

public class PriorityQueueExample {
    static void main(String[] args) {
        int arr[] = {10, 5, 20, 28, 15};
        int k = 2;// it get second largest element
        PriorityQueue<Integer> pq = new PriorityQueue<>();
// use this for smallest PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());

        for (int num:arr){
           pq.add(num);

           if (pq.size() > k){
               pq.poll();// it remove all smallest number & only left bigger
           }
        }
        System.out.println(k + "nd largest element: " + pq.peek());
    }
}
