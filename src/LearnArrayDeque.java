import java.util.ArrayDeque;

public class LearnArrayDeque {
    public static void main(String[] args) {
        ArrayDeque<Integer> adq =new ArrayDeque<>();
        adq.offer(12);
        adq.offer(55);
        adq.offer(122);
        adq.offerFirst(55);//would add at first
        adq.offerLast(33);
        System.out.println(adq);
        //
        System.out.println(adq.peek());
        System.out.println(adq.peekFirst());
        System.out.println(adq.peekLast());
        //
        System.out.println(adq.poll());
        System.out.println("poll()"+adq);
        //
        System.out.println(adq.pollFirst());
        System.out.println(adq);
        //s
        System.out.println(adq.pollLast());
        System.out.println(adq);
    }
}
