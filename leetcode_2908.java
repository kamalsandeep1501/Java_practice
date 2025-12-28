import java.util.*;
public class leetcode_2908 {
    public static void main(String[] args) {
        int [] arr={8,6,1,5,3};
        int [] leftarr=new int [arr.length];
        int [] rightarr=new int [arr.length];

        int left=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>left){
                leftarr[i]=left;
            }
            else{
                leftarr[i]=Integer.MAX_VALUE;
            }
            left=Math.min(left,arr[i]);
            }

        int right=Integer.MAX_VALUE;
        for(int i=arr.length-1;i>=0;i--){
            if(arr[i]>left){
                rightarr[i]=right;
            }
            else{
                rightarr[i]=Integer.MAX_VALUE;
            }
            right=Math.min(right,arr[i]);
            }

            System.out.println(Arrays.toString(leftarr));
            System.out.println(Arrays.toString(rightarr));
            
        }
        
    }
    

