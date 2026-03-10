class B
{
   static void m1()
   {
     System.out.print("Hello Cvcorp");
   }
   static void m2()
   {
    m1();
    System.out.print("Hi");
    m1();
   }
   public static void main(String[] a)
   {
    m2();
   }
}