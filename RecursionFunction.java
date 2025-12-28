public class RecursionFunction {
    public static boolean Palindrome(String str,int left,int right){
        if (left>=right) {;
            return true;
        }
        else if(str.charAt(left)!=str.charAt(right)){
            return false;  
        }
        return Palindrome(str, left+1, right-1); 
    }
    public static void main(String[] args) {                                
        String str = "racecar";
        int left=0;
        int right=str.length()-1;
        if(Palindrome(str, left, right)){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not Palindrome");
        }

    }
} 