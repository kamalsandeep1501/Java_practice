public class ValidPalindrome {
    public static void main(String[] args) {
        String str="A man, a plan, a canal: Panama";
        String str1=str.replaceAll("[^a-zA-Z]","").toLowerCase();
        System.out.println(str1);
        String rev="";
        for(int i=str1.length()-1;i>=0;i--){
            rev+=str1.charAt(i);

        }
        System.out.println(rev);
        if(str1.equals(rev)){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not Palindromw");
        }
    }
    
}
