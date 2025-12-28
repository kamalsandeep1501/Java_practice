public class fibo {
    public static int fibo(int n){
        // if(n==0){
        //     return n;
        // }
        //if(n==1){
         //   return n;
        //}

        // return fibo(n-1)+fibo(n-2);
        if(n==1){
            return 1;
        }
        if (n==0) {
            return 0;
        
            
        }
        int a=0,b=1;
        for(int i=2;i<=n;i++){
            int next=a+b;
            System.out.println(next);
            a=b;
            b=next;
        }
        return b;
    }
    public static void main(String[] args) {
       //System.out.println(fibo(5));

        int a=0,b=1;
        System.out.println(a);
        System.out.println(b);
        for(int i=2;i<10;i++){
            int next=a+b;
            System.out.println(next);
            a=b;
            b=next;
        }
        
    }
}
