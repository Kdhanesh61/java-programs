import java.util.*;
class A
{
    static Scanner sc=new Scanner(System.in);
    int a=sc.nextInt();
    int b=sc.nextInt();
    Boolean c=sc.nextBoolean();
    static String s=sc.next();
    static char d=sc.next().charAt(0);
    public static void main(String[] args)
    {
         A obj=new A();
         System.out.println(obj.a);
         System.out.println(obj.b);
         System.out.println(obj.c);
         System.out.println(s);
         System.out.println(d);
     }
}