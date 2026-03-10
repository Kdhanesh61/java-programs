import java.util.*;
class A
{
   static void m1(int a, int b)
   {
     System.out.print(a+b);
   }
   static void m2(int a, int b)
   {
     System.out.print(a*b);
   }
   public static void main(String[] args)
   {
     static Scanner sc=new Scanner(System.in);
      int n=sc.nextInt()'
     System.out.print("1 m1, 2 m2");

     if(n==1)
     {
       int x=sc.nextInt();
       int y=sc.nextInt();
       m1(x,y);
     }
     else if(n==1)
     {
       int x=sc.nextInt();
       int y=sc.nextInt();
       m2(x,y);
     }
     else
     {
       System.out.print("Incorrect option");
     }

}