public class Freq {
    public static void main(String[] args) {
        String str="hello";
        char [] arr= str.toCharArray();
        int [] fre = new int[26];
        for(int i=0;i<arr.length;i++){
            fre[arr[i]-'a']+=1;
        }
        for(int i=0;i<fre.length;i++){
            System.out.println(i+1+" "+fre[i]+" "+(char)(i+'a'));
        }
    }
    
}
