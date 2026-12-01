package collections;

import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class QueueExample {
    static void main(String[] args) {
        Queue<Integer> qq=new LinkedList<>();

        qq.add(33);
        qq.add(13);
        qq.add(47);
        qq.add(null);
        qq.add(13);
        qq.add(88);
        qq.add(null);
        qq.add(8);
        System.out.println(qq);

        Queue<Integer> mm=new PriorityQueue<Integer>();
        mm.add(12);
        //mm.add(null);
        mm.add(46);
        mm.add(12);
        mm.add(78);
        mm.add(3);
        System.out.println("PriorityQueue: "+mm);
    }
}
