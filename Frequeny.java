public class Frequeny {
    public static void main(String[] args) {
        // int [] arr={100,1,1,2,3,3,2,5,11,23,53,53,24,53,13};
        // int max=arr[0];
        // for(int i : arr){
        //     if(i>max){
        //         max=i;
        //     }
        // }
        // int [] fre= new int[max+1];
        // for(int i =0;i<=arr.length-1;i++){
        //     if(fre[arr[i]]>=1){
        //         fre[arr[i]]+=1;
        //     }
        //     else{
        //         fre[arr[i]]=1;
        //     }
        // }
        // for(int i=0;i<=fre.length-1;i++){
        //   if(fre[i]>=1){
        //       System.out.println(i+" frequeny"+" "+fre[i]);
        //   }
        // }

        int [] arr={1,2,2,3,4,4,4,5};
        int[] visited= new int [arr.length];
        for(int i=0;i<arr.length;i++){
            if(visited[i]==-1) continue;
            int count=1;
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    count=count+1;
                    visited[j]=-1;
                }
               
            }
            visited[i]=count;

        }
        for(int i=0;i<visited.length;i++){
            if(visited[i]!=-1){
                System.out.println(arr[i]+" "+visited[i]);
            }
        }
    }
    
}
