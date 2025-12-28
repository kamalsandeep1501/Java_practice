public class practiceString {
    public static void main(String[] args) {
    //String str="Hello Java";
    //     String str1="Java";
    //     if(str==str1){
    //         System.out.println("same ==");
    //     }
    //     else if(str.equals(str1)){
    //         System.out.println("same equals()");
    //     }
    //     String c=" Hello java ";
    //     System.out.println(c.length());
    //     String str3=str.concat(str1);
    //     System.out.println(str3);
    //     System.out.println(str3.toLowerCase());
    //     System.out.println(str3.toUpperCase());
    //    System.out.println(str.compareTo(str1));
    // System.out.println(str);
    // String str1=str.replace("Java","World");
    // System.out.println(str1);


    // palindrome
    String str1="JAVA";
    String rev="";
    for(int i=str1.length()-1;i>=0;i--){
        rev+=str1.charAt(i);
    }
    System.out.println(rev);
    if(str1.equals(rev)){
        System.out.println("Palindrome");
    }
    else{
        System.out.println("Not palindrome");
    }
    // count vowel and constant
    int vowelCount=0;
    int constantCount=0;
    String str=str1.toLowerCase();
    for(int i=0;i<str.length();i++){
        if(str.charAt(i)=='a' || str.charAt(i)=='e' || str.charAt(i)=='o' || str.charAt(i)=='i' || str.charAt(i)=='u'){
            vowelCount++;
        }
        else{
            constantCount++;
        }
    }
    System.out.println(vowelCount);
    System.out.println(constantCount);

    // find Length
   

    }
   
}
