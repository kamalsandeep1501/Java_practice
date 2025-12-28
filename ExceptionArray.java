public class ExceptionArray {
    static void arrayException(int arr[],int pos) throws ArrayIndexOutOfBoundsException{
        System.out.println(arr[pos]);
    }
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5};
        int i=90;
        try{
        arrayException(arr,i);
        }
        catch(Exception e){
            System.out.println(e);
        }        
    }
}
