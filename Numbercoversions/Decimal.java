import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int n=sc.nextInt();
	    String dec=" ";
	    while(n>0)
	    {
	        int r=n%10;
	        
	        dec=r+dec;
	        n/=10;
	    }
	    System.out.print(dec);
	}
}