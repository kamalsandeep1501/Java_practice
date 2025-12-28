public class ExceptionPractice {
    public static void test(int b) throws ArithmeticException,ClassNotFoundException{
        if(b!=0){
            int a=10;
            System.out.println(a+b);

        }
        else{
            System.out.println("Inside else");
            throw new ArithmeticException();
        }
    }
    public static void main(String[] args) {
       try{
        test(0);
       }
       catch (Exception e){
        System.out.println(e);

       }
        
    }
    
}
