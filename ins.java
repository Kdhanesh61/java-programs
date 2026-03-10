
class A
{
   int a=10;
   int b=15;
   void m1()
   {
    
   }
   A(int s)
   {
     
   }
   
}
class B extends A
{
    int c=20;
    int d=30;
    void m2()
    {
       System.out.println(c);
       System.out.println(d);
       System.out.println(a);
       System.out.println(b);
    }
    B(int z)
    {
       super("Hello");
    }
    
    B(String f)
    {
      super(100);
    }
    B()
    {
       super(56);
    }
}
public static void main(String[] args)
{
     B obj=new B(25);
     obj.m2();
     obj.m1();
}       