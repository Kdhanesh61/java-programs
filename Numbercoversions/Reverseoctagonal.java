import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String oct=sc.next();
		int c=0;
		int sum=0;
		for(int i=oct.length()-1;i>=0;i--)
		{
		    char ch=oct.charAt(i);
		    int n=ch-48;
		    int p=(int)Math.pow(8,c++);
		    sum+=p*n;
		}
		System.out.print(sum);
	}
}