public class SubString {
    public static void main(String[] args) {

         String s="abc";
        // sub(s,0,"");
        int n=1<<s.length();
        for(int i=0;i<n;i++){
            String curr="";
            for(int j=0;j<n;j++){
                if((i & (1<<j))!=0){
                    curr+=s.charAt(j);
                }  
            }
            System.err.print("{"+curr+" }");
        }
    }
        
        // String s="abc";
        // int n=s.length();

        // System.out.println("Count of continuous Substring "+(n*(n+1))/2);
        // System.out.println("Count of non Continuous Substring "+(Math.pow(2,n)-1));
        // int count=0;
        // for(int i=0;i<s.length();i++){
        //     for(int j=i+1;j<=s.length();j++){
        //         System.out.print("{"+ s.substring(i, j)+"}"+ " ");
        //         count++;
        //     }
        // }
        // static void sub(String str,int index,String curr){
        //     if(index==str.length()){
        //         System.out.println("{"+curr+"}");
        //         return;
        //     }
        //     sub(str,index+1,curr+str.charAt(index));
        //     sub(str,index+1,curr);
    }

