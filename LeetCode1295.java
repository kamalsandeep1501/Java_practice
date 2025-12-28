public class LeetCode1295 {
    static int Count(int num){
        int count=0;
        while(num>0){
            count++;
            num/=10;
        }
        return count;
    } 
    public static void main(String[] args) {
        int[] arr={555,901,482,1771};
        int evenCount=0;
        for(int num:arr){
            if(Count(num)%2==0){
                evenCount++;
            }

        }
        System.out.println(evenCount);
    }
    
}
