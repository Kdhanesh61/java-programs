import java.util.*;
class A
{
    static Scanner sc=new Scanner(System.in);
    static A obj=new A();
    int m1(int a)
    {
        System.out.println(a);
        System.out.println("m1");
        
        return sc.nextInt();
    }
    static int m2(boolean b)
    {
        obj.m1(sc.nextInt());
        System.out.println(b);
        System.out.println("m2");
        
        return sc.nextInt();
    }
    
    double m3(float c)
    {
        m2(sc.nextBoolean());
        System.out.println(c);
        System.out.println("m3");
        
        return sc.nextInt();
    }
    static int m4(char d)
    {
        obj.m3(sc.nextFloat());
        System.out.println(d);
        System.out.println("m4");
        
        return sc.next().charAt(0);
    }
    
    public static void main(String[] args)
    {
        m4(sc.next().charAt(0));
    }
    
}