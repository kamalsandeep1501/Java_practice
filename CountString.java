import java.util.Arrays;

public class CountString {
    public static void main(String[] args) {
        String s = "abcabcbb";
        char [] arr=s.toCharArray();
        
        Arrays.sort(arr);
        System.out.println(arr);
        int max=1;
        for(int i=0;i<arr.length;i++){
            int count=0;
           for(int j=i+1;j<arr.length;j++){
            if(arr[i]!=arr[j]){
                count++;
            }
            else{
                break;
            }
           }
            if(count>=max){
                max=count;
            }
        }
        System.out.println(max);
       
    }
    
}
