import java.util.*;
class A
{
    static Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    A(int n)
    {
        System.out.println(n);
        System.out.println("Main");
    }
    public static void main(String[] args)
    {
        System.out.println("Hello world");
        new A(25);
    }
}