import java.util.*;
class A
{
    static Scanner sc=new Scanner(System.in);
    static A obj=new A();
    static void m1()
    {
        System.out.println("m1 static");
    }
    void m2()
    {
        m1();
        System.out.print("m2 non");
    }
    static void m3(int a)
    {
        
        System.out.print(a);
        System.out.print("m3 static");
        obj.m2();
    }
    void m4(boolean b)
    {
        System.out.print(b);
        System.out.print("m4 non");
        m4(sc.nextBoolean());
    }
    static m5()
    {
        System.out.print("m5 static");
        return sc.nextInt();
    }
    int m6()
    {
        System.out.print("m6 non");
        returnn sc.nextInt();
    }
    static m7(float c)
    {
        System.out.print(c);
        System.out.print("m7 static");
        return sc.nextInt();
    }
    int m8(string s)
    {
        System.out.print(s);
        System.out.print("m8 non");
        return sc.next();
    }
    
    public static void main(String[] args)
    {
        
    }
}