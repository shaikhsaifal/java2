import java.util.HashMap;
import java.util.Map;
public class learnmaps {
    public static void main(String[] args) {
        Map<String,Integer> numbers =new HashMap<>();
        numbers.put("one",1);//here "one" is key and 1 is value pair, key must ne unique and value pair could vary
        numbers.put("Two",2);
        numbers.put("Three",3);
        numbers.put("Three",03);
        numbers.putIfAbsent("Two",02);//or
        if(!numbers.containsKey("Two")){
            numbers.put("Two",002);
        }
        System.out.println(numbers);
        //remeber maps have entry
        for (Map.Entry<String,Integer>e: numbers.entrySet())
    }
}
