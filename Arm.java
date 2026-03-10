import java.util.*;

class Armstrong
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if(isArm(n))
        {
            System.out.println("Armstrong");
        }
        else
        {
            System.out.println("Not Armstrong");
        }
    }

    static boolean isArm(int n)
    {
        int c = digits(n);
        int sum = 0;
        int t = n;

        while(t > 0)
        {
            int r = t % 10;
            sum += (int)Math.pow(r, c);
            t = t / 10;
        }

        if(sum == n)
            return true;
        else
            return false;
    }

    static int digits(int n)
    {
        int c = 0;
        while(n > 0)
        {
            c++;
            n = n / 10;
        }
        return c;
    }
}