import java.util.*;
public class ArrayList1 {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        for(int i=0;i<5;i++){
            ArrayList<Integer> childlist = new ArrayList<>();
            for(int j=0;j<5;j++){
                childlist.add(j);
            }
            list.add(childlist);
        }
        System.out.println(list);

      
    }
}
