import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

public class priorityqueue {
    public static void main(String[] args) {
        Queue<Integer> pq =new PriorityQueue<>(Comparator.reverseOrder());//it would convert to max heap ds

        pq.offer(11);
        pq.offer(23);
        pq.offer(33);
        pq.offer(1);
        //now see the magic the list would be in heap data structre
        System.out.println(pq);
        pq.poll();
        System.out.println(pq);
        System.out.println(pq.peek());
    }
}
