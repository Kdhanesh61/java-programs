import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String hex = "";

        while (n > 0) {
            int r = n % 16;

            if (r >= 0 && r <= 9) {
                hex = r + hex;
            } else {
                char ch = (char)(r + 55); // A-F
                hex = ch + hex;
            }

            n /= 16;
        }

        System.out.print(hex);
    }
}