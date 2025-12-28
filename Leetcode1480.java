public class Leetcode1480 {
    public static void main(String[] args) {
        
        int [] arr={1,2,3,4};
        int [] result= new int [arr.length];

        for(int i=0;i<arr.length;i++){
            int sum=0;
            for(int j=0;j<=i;j++){
                sum+=arr[j];
            }
            result[i]=sum;
        }
        for(int num:result){
            System.out.print(num+" ");
        }
    }
    
}
