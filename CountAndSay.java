public class CountAndSay {
    public static void main(String[] args) {
        int n=4;
        for(int i=1;i<=n;i++){
            
            String str="1";
            for(int j=1;j<str.length();j++){
                str+=String.valueOf(i);
            }
            System.out.println(str);
        }
    }
    
}
