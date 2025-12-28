import java.util.*;

public class HashSetPractice {
    public static void main(String[] args) {
        // Set<Integer> set = new HashSet<>();
        //Set<Integer> set =new  LinkedHashSet<>();
        Set<Integer> set = new TreeSet<>();
        System.out.println(set);
        set.add(10);
        set.add(100);
        set.add(10);
        set.add(11);
        set.add(13);
        System.out.println(set);

    }
    
}
