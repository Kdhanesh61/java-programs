import java.util.*;
Interface A
{
    int m1(int a);
}
Interface B
{
    Static Scanner sc=new Scanner(System.in);
    String m2(float b);
    default int m3(String c)
    {
        System.out.print(c);
        return sc.next();
    }
}
Interface C
{
    Boolean m4(long d);
}

abstract class D implements A,B,C
{
     abstract char m5(int e);
     static Boolean m6(char ch)
     {
          System.out.print(ch);
          return sc.nextBoolean();
     }
     D(Strig s)
     {
         System.out.print(s);
     }
}
class E1 extends D
{
     public int m1(int a)
     {
        System.out.print(a);
        System.out.print("E1");
        return sc.nextInt();
     }
     public String m2(float b)
     {
        System.out.print(b);
        return sc.next();
     }
     public Boolean m4(long d)
     {
         System.out.print(d);
         return sc.nextBoolean();
     }
     char m5(int e)
     {
        System.out.print(e);
        return sc.next().charAt(0);
     }
}
class E2 extends D
{
     public int m1(int a)
     {
        System.out.print(a);
        System.out.print("E2");
        return sc.nextInt();
     }
     public String m2(float b)
     {
        System.out.print(b);
        return sc.next();
     }
     public Boolean m4(long d)
     {
         System.out.print(d);
         return sc.nextBoolean();
     }
     char m5(int e)
     {
        System.out.print(e);
        return sc.next().charAt(0);
     }
}
class E3 extends D
{
     private int number;
     public int getNumber()
     {
         return number;
     }
     public void setNumber(int number)
     {
         this.number=number;
     }
     public int m1(int a)
     {
        System.out.print(a);
        System.out.print("E3");
        return sc.nextInt();
     }
     public String m2(float b)
     {
        System.out.print(b);
        return sc.next();
     }
     public Boolean m4(long d)
     {
         System.out.print(d);
         return sc.nextBoolean();
     }
     char m5(int e)
     {
        System.out.print(e);
        return sc.next().charAt(0);
     }
}
class Test
{
    static Scanner sc=B.sc;
     static A invoke(D obj)
     {
         System.out.print(
          


       
     