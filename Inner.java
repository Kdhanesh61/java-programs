import java.util.*;
class A
{
    static Scanner sc=new Scanner(System.in);
    void m1(int a)
    {
       System.out.print(a);
    }
   class B   //
   {
       B(Boolean b)
       {
           System.out.print(b);
       }
       void m2(long l)   //
       {
           System.out.print(l);
           class C
           {
               void m3(boolean p)
               {
                System.out.print(p);
             
            
                }
            }
            C x=new C();
            x.m3(sc.nextBoolean());
            
        }
    }
    static class D
    {
        static int m4(String d)
        {
            System.out.print(d);
            return sc.nextInt();
        }
        boolean m5(char ch)
        {
            System.out.print(ch);
            return sc.nextBoolean();
        }
        class E
        {
            
            void m6(double e)
            {
                System.out.print(e);
                System.out.print("m6");
            }
                
            
            
        }
    }
}
    class Test
    {
        public static void main(String[] args)
        {
            Scanner sc=A.sc;
            A x=new A();
            x.m1(sc.nextInt());
            A.B x1=x.new B(sc.nextBoolean());
            x1.m2(sc.nextLong());
            System.out.print(A.D.m4(sc.next()));
            A.D x2=new A.D();
            System.out.print(x2.m5(sc.next().charAt(0)));
            A.D.E x3=x2.new E();
            x3.m6(sc.nextDouble());
            
        }
    }
    
      