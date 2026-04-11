import java.util.Scanner;
class A
{
   static  Scanner sc=new Scanner(System.in);
   static int a = sc.nextInt();
   String s= sc.next();


   void m1()
   {
       System.out.print("M1 method");
   }

   A(int e)
   {
      System.out.print(e);
      System.out.print("A cons");
   }
}

class B extends A
{
   char ch = sc.next().charAt(0);
   static boolean d = sc.nextBoolean();

   void m2()
   {
      System.out.println(s);
      System.out.println(ch);
   }

   B(float z)
   {
      super(sc.nextInt()); 
      System.out.print(z);
   }

   B(String s)
   {
      this(sc.nextFloat());
      System.out.print(s);
   }

   B()
   {
      this(sc.next());
   }
   public static void main(String[] args)
   {
      System.out.print(a);
      System.out.print(d);
      B obj = new B();
      obj.m2();
      obj.m1();
   }

}

  