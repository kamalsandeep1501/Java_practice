

public class oddeven {
    public static int prime(int n){
        if(n<=1){
            return 0;
        }
        for(int i=2;i<n/2;i++){
            if(n%i==0){
                return 0;
            }
        }
        return 1;
    }
    public static void main(String[] args) {
        int res=prime(43);
        if(res==0){
            System.out.println("prime not ");
        
        }
        else{
            System.out.println("prime");
        }

    }
    
}
