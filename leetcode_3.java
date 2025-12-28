import java.util.*;
public class leetcode_3 {
    public static void main(String[] args) {
        String s="abcabcbb";
        Set<Character> set=new HashSet<>();
        int left=0;
        int max=0;
        for(int right=0;right<s.length();right++){
            char c=s.charAt(right);

            while(set.contains(c)){
                set.remove(s.charAt(left));
                left++;
            }
            set.add(c);
            max=Math.max(max,right-left+1);
          
        }
        System.out.print(max);

      
    }
    
}
