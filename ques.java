import java.util.*;
class A
{
  static Scanner sc=new Scanner(System.in);
  static Boolean a=sc.nextBoolean();
  static int b=sc.nextInt();
  char c=sc.next().charAt(0);
  float d=sc.nextFloat();
  
  static void m1()
  {
   A obj=new A();
   System.out.print(b);
   System.out.print(a);
   System.out.print(obj.c);
   System.out.print(obj.d);
   obj.m2();
   }
   void m2()
   {
    System.out.print(a);
    System.out.print(b);
    System.out.print(c);
    System.out.print(d);
   }
   public static void main(String[] args)
   {
     m1();
   }
}
   
