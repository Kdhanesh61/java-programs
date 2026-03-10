import java.util.*;
class Student
{
   static Scanner sc=new Scanner(System.in);
   String std_name=sc.next();
   int std_id=sc.nextInt();
   long std_batch=sc.nextLong();
   
   Student(String std_name, int std_id, long std_batch)
   {
      this. std_name=std_name;
      this.std_id=std_id;
      this.std_batch=std_batch;
   }
    static void display(String std_name, int std_id, long std_batch)
   {
      System.out.println("std_name :" +std_name);
      System.out.println("std_id :"+std_id);
      System.out.println("std_batch :"+std_batch);
   }
   public static void main(String[] args)
   {
      display(sc.next(), sc.nextInt(), sc.nextLong());
      display(sc.next(), sc.nextInt(), sc.nextLong());

   }
}