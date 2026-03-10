import java.util.*;
class A
{
    static Scanner sc=new Scanner(System.in);
    boolean m1(int n)
    {
      if(n%2==0)
      {
        return true;
      }
      else
      {
         return false;
      }
   }
   public static void main(String[] args)
   {
      A obj=new A();
      obj.m1(sc.nextInt());
      System.out.print(obj.m1(sc.nextInt()));
   }

}