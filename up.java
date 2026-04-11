import java.util.*;
class A
{ 
    void m1(int a)
    {
         System.out.print(a);
         System.out.print("m1");
    }
    void m2(float b)
    {
        System.out.print(b);
        System.out.print("m2");
    }
}
class B extends A
{
     void m3(String s)
     {
         System.out.print(s);
         System.out.print("m3");
     }
     void m4(char c)
     {
        System.out.print(c);
        System.out.print("m4");
     }

     public static void main(String[] args)
     {
         Scanner sc=new Scanner(System.in);
         A obj=new B();
         obj.m1(sc.nextInt());
         obj.m2(sc.nextFloat());

         
     }
}