import java.util.*;
class A
{
   static Scanner sc=new Scanner(System.in);
   double balance=sc.nextDouble();
   String withdraw(double amount)
   {
     if(amount>balance)
     {
       return "withdraw Failed";
     }
     else if(amount<0)
     {
        return "inproper funds";
     }
     balance=balance-amount;
     return " withdraw successful";
     

   }
   String deposit(double amount)
   {
       if(amount>0)
       {
         balance=balance+amount;
         return " deposit successful"; 
       }
       else
       {
            return " inproper amount";
       }
    }
    double balance()
    {
         return balance;
    }
    public static void main(String[] args)
    {
       
       Bank obj=new Bank();
       boolean b=true;
       while(b)
       {
          System.out.println("press 1 for withdraw");
          System.out.println("press 2 for deposit");
          System.out.println("press 3 for balance");
          System.out.println("press 4 for exit");
  
         int n=sc.nextInt();
         switch(n)
         {
           case 1:
                  System.out.println(obj.withdraw(sc.nextDouble()));
                  break;
           case 2:
                  System.out.println(obj.deposit(sc.nextDouble()));
                  break;
           case 3:
                  System.out.println(obj.balance());
                  break;
           case 4:
                   b=false;
                   break;
          }
       }
    }
}