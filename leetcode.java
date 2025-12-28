public class leetcode {

    public static void main(String[] args) {
        
        int arr [] = {2,3,6};
        int target =9;
        int left=0;
        int right=arr.length-1;

        while(left<right){
            int sum=arr[left]+arr[right];

            if(sum==target){
                System.out.println("index are :"+left+" "+right);
                break;
            }
            else if(sum<target){
                left++;
            }
            else{
                right--;
            }
           
        }
    

}
}