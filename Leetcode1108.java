public class Leetcode1108 {
    public static void main(String[] args) {
        String str = "1.1.1.1";
        String str1="";
        // String str1=str.replace(".","[.]");
        // System.out.println(str1);

        for(int i=0;i<=str.length()-1;i++){
            if(str.charAt(i)!='.'){
                str1+=str.charAt(i);

            }
            else{
                str1+="[.]";
            }
        }
        System.out.println(str1); 
    }
    
}
