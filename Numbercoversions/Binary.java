
import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int n=sc.nextInt();
	    String bin=" ";
	    while(n>0)
	    {
	        int r=n%2;
	        
	        bin=r+bin;
	        n/=2;
	    }
	    System.out.print(bin);
	}
}