class MyCustomClass extends Exception{
    MyCustomClass(String message){
        super(message);
    }
}


public class ExceptionCustom {
    static void canVote(int n) throws MyCustomClass{
        if(n>=18){
            System.out.println("Eligible To vote");
        }
        else{
            throw new MyCustomClass("Not Eligible");
        }

    }
    public static void main(String[] args) {
      
        try{
            canVote(12);
        }
        catch(Exception e){
            System.out.println(e);
            e.printStackTrace();
        }
        
    }
}
