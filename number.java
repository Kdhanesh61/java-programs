import java.util.*;
class A{
   public static void main(String[] args)
   {
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();

      int c=0;
      for(int i=1;i<=n;i++)
      {
        if(i%2==0)
        {
            c++;
            if(c==1)
            {
              System.out.print("1");
            }
            else
            {
              System.out.print(", 1");
        }
        else if(i%3==0)
        {
           System.out.print(", A");
        }
        else
        {
          System.out.print(", @");
        }
      
  }

            