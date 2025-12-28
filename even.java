public class even 
{
    public static void main(String[] args) 
{
    //     for(int i=0;i<2;i+=2)
    //     {
    //         System.out.println(i);
    //     }
     

    int num=123456;
    int count=0;
    while (num>0) 
    {
        num/=10;
        count++;
    }
    System.out.println(count);

    
}
}
