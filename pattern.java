public class pattern {
    public static void main(String[] args) {
        for (int i = 0; i <5; i++)
        {
           if(i==0)
           {
                for (int j=0;j<5;j++)
                {
                    System.out.print("* ");
                }
                
           }
           else if(i==0)
           {
            for (int a=0;a<3;a++)
            {
                System.out.println("*");
            }
           }
           
           else if (i==2)
           {
            System.out.println();
            for (int k=0;k<3;k++)
            {
                System.out.println("    *");
            }  
           }
           else if(i==4)
           {
            for (int s=0;s<5;s++)
            {
                System.out.print("* ");
            } 
            
           }
        }

    }

}
