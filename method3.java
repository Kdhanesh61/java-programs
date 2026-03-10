
class A
{  
   void m1()
   {
       System.out.print("method one");
   }
   void m2()
   {
      System.out.println("hello");
      m1();
    }
   public static void main(String[] a)
   {
    A obj=new A();
    obj.m2();
   }
}
    