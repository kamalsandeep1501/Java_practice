import java.util.Arrays;
public class MultiplyRecurison {
    public static int helper(int n,int[] arr){
        if(n<=2){
            return n;
        }
        if(arr[n]!=-1){
           
            return arr[n];
        }
        arr[n]=helper(n-3,arr)+helper(n-2, arr)+helper(n-1, arr);
        return arr[n];
    }
    public static void main(String[] args) {
       int n=8;
       int [] arr=new int[n+1];
       Arrays.fill(arr,-1);
       System.out.println(helper(n, arr));

    }
    
}
