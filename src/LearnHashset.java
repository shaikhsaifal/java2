import java.util.HashSet;
import java.util.Set;

public class LearnHashset {
    public static void main(String[] args) {
        Set<Integer> s =new HashSet<>();
        s.add(32);
        s.add(62);
        s.add(52);
        s.add(2);
        s.remove(2);
        System.out.println(s.isEmpty());
        System.out.println(s.size());
        System.out.println(s);//lemme give you properties:
        //everytime the order would be random based on hashing
        //now orders are defined
        //no repeat values allowed in sets
        System.out.println(s.contains(32));
        s.clear();
    }
}
