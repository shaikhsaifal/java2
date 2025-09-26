import java.util.HashSet;
import java.util.Set;

public class LearnLinkedHashSet {
    public static void main(String[] args) {
        Set<Integer> s =new HashSet<>();
        //linked hashset would give you in order
        s.add(32);
        s.add(62);
        s.add(52);
        s.add(2);
        s.remove(2);
        System.out.println(s.isEmpty());
        System.out.println(s.size());
        System.out.println(s);
        System.out.println(s.contains(32));
        s.clear();
    }
}
