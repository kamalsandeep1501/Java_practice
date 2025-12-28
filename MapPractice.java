import java.util.*;
public class MapPractice {
    static ArrayList<Integer> addList(ArrayList<Integer> lst,int a){
        for(int i=1;i<=5;i++){
            lst.add(i*a);
        }
        return lst;
    }
    public static void main(String[] args) {
        // HashMap <Integer,ArrayList<Integer>> map = new HashMap<>();
        // ArrayList<Integer> list1= new ArrayList<>();
        // addList(list1,1);
        // ArrayList<Integer> list2= new ArrayList<>();
        // addList(list2,2);
        // ArrayList<Integer> list3= new ArrayList<>();
        // addList(list3,3);
        // map.put(1, list1);
        // map.put(2, list2);
        // map.put(3, list3);
        // System.out.println(map.keySet());
        // for(int num: map.keySet()){
        //     System.out.println(map.get(num));
        // }

        String Str = "Programming";
        Map<Character,Integer> map = new HashMap<>();
        for(char ch : Str.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
            
        }
        System.out.println(map.keySet());
        for(char ch : map.keySet()){
            System.out.println(map.get(ch));
        }
    }
    
}
