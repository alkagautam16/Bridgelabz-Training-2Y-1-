package Queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class QueueBasic2 {
    static void main(String[] args) {
        Queue<Integer> q1=new ArrayBlockingQueue<>(4);
        Queue<Integer> q=new LinkedList<>();
        q1.add(10);
        q1.add(20);
        q1.add(30);
        q1.add(40);
        System.out.println(q1);
//        try {
//            q1.add(50);
//        }catch(IllegalStateException e){
//            System.out.println(e);
//        }
        q1.offer(50);
        System.out.println(q1);

        // q1.remove();
    }
}