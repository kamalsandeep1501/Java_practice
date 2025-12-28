
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Stack;
public class leetcode_1944 {
    public static void main(String[] args) {
        int arr [] ={10,6,8,5,11,9};
        int n=arr.length;
        int ans[] = new int [n];
        Stack<Integer> st=new Stack<>();
        for(int i=n-1;i>=0;i--)
            {
            int count=0;
            while(!st.isEmpty() && st.peek()<arr[i]){
                st.pop();
                count++;
            }
            if(!st.isEmpty()){
                count++;
            }
            ans[i]=count;
            st.push(arr[i]);
        }
        System.out.println(Arrays.toString(ans));

    }
    
}
