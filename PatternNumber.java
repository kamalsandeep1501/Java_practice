public class PatternNumber {
    public static void main(String[] args) {
       int n=5;
       for(int i=n;i>0;i--){
        for(int j=i;j>1;j--){
            System.out.print("  ");
        }
        for(int j=0;j<=n-i;j++){
            System.out.print(j+" ");
        }
        for(int j=n-i;j>0;j--){
            System.out.print((j-1)+" " );
        }
        System.out.println();
       }
       for(int i=1;i<n;i++){
        for(int j=0;j<i;j++){
            System.out.print("  ");
         }
        for(int j=0;j<n-i;j++){
            System.out.print(j+" ");
        }
        for(int j=n-i-1;j>0;j--){
        System.out.print(j-1+" ");

       }
       System.out.println();
    }


    
   

    }
}
    

