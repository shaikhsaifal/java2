import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class learnArrayList {
    public static void main(String[] args) {
//            String[] StudentsName =new String[30];
//            StudentsName[0] ="Saifal";
////            StudentsName[30] ="saif"; it will throw error bcoz  of arrays limitations and max size
        ArrayList<String> patients=new ArrayList<>();
        patients.add("Saifal");

        List<Integer> list =new ArrayList();
        list.add(1);
        list.add(2);
        System.out.println(list);
        //very important
        list.add(2,50);
        System.out.println(list);
        //
        List <Integer> newList =new ArrayList();
        newList.add(150);
        newList.add(22);
        //very imp
        list.addAll(newList);
        System.out.println(list);
        //
        list.remove(1);
        list.remove(Integer.valueOf(22));
        System.out.println(list);
//        list.clear();//cler whole list
//        System.out.println(list);
        //
        list.set(2,333);
        System.out.println(list);
        //
        System.out.println(list.contains(2));//it cheks whther 2 is present or not in the list
        //now lets use for loop
        for (int i=0; i< list.size();i++){
            System.out.println("Element is"+" "+list.get(i));
        }
        //now lets use for eachloop
//        for (Integer a:list){
//            System.out.println("forElement is"+" "+list.get(a));
//        }
        // iterator
        Iterator<Integer> it =list.iterator();
        while(it.hasNext()){
            System.out.println("iertator"+ it.next());
        }
    }
}
