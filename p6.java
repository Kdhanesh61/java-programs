import java.util.*;
class A
{
    static Scanner sc=new Scanner(System.in);
    String name;
    int id;
    A()
   {
      this(sc.next(), sc.nextInt());
   }

    A(String name, int id)
    {
        this.name=name;
        System.out.println(name);
        this.id=id;
        
        System.out.println(id);
    }
       
   public static void main(String[] args)
   {
       A obj=new A();
   }
}