import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int n=sc.nextInt();
	    String oct=" ";
	    while(n>0)
	    {
	        int r=n%8;
	        
	        oct=r+oct;
	        n/=8;
	    }
	    System.out.print(oct);
	}
}