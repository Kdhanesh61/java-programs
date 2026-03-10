import java.util.*;
class A
{
    static int  m1(int a, int b)
    {
     if(a%2==0)
     {
         return (a+b);
     }
     else
     {
         return (a*b);
      }
    }
    public static void main(String[] args)
    {
       Scanner sc=new Scanner(System.in);
       int res=m1(sc.nextInt(), sc.nextInt());
       if(res%2==0)
       {
          System.out.print("Square:" +res*res);
       }
       else
       {
         System.out.print("Cube:" +res*res*res);
       }
     } 
    
 
   
}