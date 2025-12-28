public class leetcode5 {
    public static void main(String[] args) {
        String s = "babad";
        String res = "";
        for (int i = 0; i < s.length(); i++) {
            res += '#';
            res += s.charAt(i);
        }
        res += '#';
        System.out.println(res);
        char[] arr = res.toCharArray();
        int arr1[] = new int[arr.length];
        int max=0;
        int indexMax=0;
        for (int i = 0; i < arr.length; i++) {
            int left = i - 1;
            int right = i + 1;
            if(left>=0 && right<arr.length){
            if(arr[left]==arr[right]){
               arr1[i]=count(arr,left,right);
               if(arr1[i]>max){
                max=arr1[i];
                indexMax=i;
            }   
            }
        }
    }
        String result="";
        for(int i=indexMax-max;i<=indexMax+max;i++){
            if(arr[i]!='#'){
                result+=arr[i];
            }
        }
        System.out.println("Result "+result);
    }

    static int count(char[] arr, int left, int right) {
        int count = 0;
        while (left >= 0 && right < arr.length && arr[left] == arr[right]) {
            count++;
            left--;
            right++;
        }
        return count;
    }   
}
