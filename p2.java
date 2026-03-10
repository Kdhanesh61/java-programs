import java.util.*;
class A
{
    static Scanner sc=new Scanner(System.in);
    
    String m1(Boolean b)
    {
       System.out.print(b);
       
       return sc.next();
    }
    static double m2(String s)
    {
         System.out.print(s);
         return sc.nextDouble();
    }
     double m3(char ch)
    {
       System.out.print(ch);
       return sc.nextDouble();
    }
     public static void main(String[] args)
    {
       A obj=new A();
       obj.m1(sc.nextBoolean());
       System.out.println(obj.m1(sc.nextBoolean()));

       m2(sc.next());
       System.out.println(m2(sc.next()));

       obj.m3(sc.next().charAt(0));
       System.out.println(obj.m3(sc.next().charAt(0)));
     }
       
       
    


}