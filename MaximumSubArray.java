public class MaximumSubArray {
    public static void main(String [] args) 
    {
        int [] arr={-1,-2,-2,-3};
        int max=0;
        int sum=0;
        int sqsum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];

            if(sum>max){
                max=sum;
            }
            if(sum<0){
                sum=0;
            }

            if(arr[i]>0){
                sqsum+=arr[i];
            }
        }
       

        if(max==0){
            max=Integer.MIN_VALUE;
            for(int i=0;i<arr.length;i++){
                max=Math.max(max,arr[i]);
            }
            sqsum=max;
        }
         System.out.println(max);
        System.out.println(sqsum);
       }
      

    }

    





//  int [] arr={1,2,3,4};
//         int max1=0;
//         int max2=0;
//         for(int i=0;i<arr.length;i++){
//             for(int j=i+1;j<=arr.length;j++){
//                 int sum1=0;
//                 int sum2=0;

//                 for(int k=i;k<j;k++){
//                     System.out.print(arr[k]+" ");
//                     if(arr[k]>0){
//                         sum1+=arr[k];
//                     }
//                     sum2+=arr[k];
//                 }
//                 System.out.println();
//                 if(sum1>max1){
//                     max1=sum1;
//                 }
//                 if(sum2>max2){
//                     max2=sum2;
//                 }


//             }
//         }
//         System.out.println("Maximum Subarray Sum (considering only positive numbers): "+max1);
//         System.out.println("Maximum Subarray Sum (considering all numbers): "+max2);