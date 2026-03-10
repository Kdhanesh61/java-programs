import java.util.*;

class Demo
{
    static Scanner sc = new Scanner(System.in);
    static int a = sc.nextInt();
    
    static int m1(int a)
    {
        System.out.println(a);
        System.out.println("m1");
        return 10;
    }
    
    int m2(boolean b)
    {
        System.out.println(b);
        System.out.println("m2");
        m1(5);
        return 25;
    }

    Demo(Demo obj)
    {
        System.out.println("Argumented parameter");
        int value = m2(true);  
        System.out.println(value);  
    }

    Demo()
    {
        System.out.println("No Arg");
    }

    Demo(String name)
    {
        this(new Demo());  
        System.out.println(name);
        System.out.println("Parameterized");
    }
    
    public static void main(String[] args)
    {
        Demo obj = new Demo("Dhanesh");
    }
}