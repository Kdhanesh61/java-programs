import java.util.Scanner;
class B
{
    static Scanner sc=new Scanner(System.in);
    static int a=sc.nextInt();
    char ch=sc.next().charAt(0);

    {
        System.out.print("Dhanesh");
    }

    B(int a)
    {
        System.out.print(a);
        System.out.print("B constructor");
    }
    void m1()
    {
        System.out.print("m1 method");
    }
}
class A extends B
{
    static boolean b=sc.nextBoolean();
    String s=sc.next();

    A()
    {
        super(sc.nextInt());
        System.out.print("A constructor");
    }

    public static void main(String[] args)
    {
        System.out.print(a);
        A obj=new A();
        obj.m1();
    }
}