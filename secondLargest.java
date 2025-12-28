public class secondLargest {
    static int[] removeValue(int []arr,int key){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==key){
                arr[i]=Integer.MIN_VALUE;
            }
        }
        return arr;
        
    }
    static int maxValue(int []arr){
        int max=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        return max;
    }
    public static void main(String[] args) {
        int[] arr={0,0,0,0,0,0};
        int k=3-1;
        for(int i=0;i<k;i++){
            int max=maxValue(arr);
            removeValue(arr, max);
        }
        
        System.out.println(maxValue(arr));



    }

    }
    

