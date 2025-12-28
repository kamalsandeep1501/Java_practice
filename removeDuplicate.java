public class removeDuplicate {
    public static void main(String[] args) {
        int [] arr={1,2,3,4,3,3,4,3};
        int []uniqe= new int  [arr.length];
        int index=0;

        for(int i=0;i<arr.length;i++){
            boolean isunique=false;
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    isunique=true;
                    break;
                }
            }
            if(!isunique){
                uniqe[index]=arr[i];
                index++;
            }
        }
        for(int i=0;i<index;i++){
        
                System.out.println(uniqe[i]);
            
        }
           
    }
    
}
