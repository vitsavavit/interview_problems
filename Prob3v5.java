
import java.util.Scanner;

public class Prob3v5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int count = 1;
        for (int i = 0; i < n; i++) {
            if (i == 0) {
                for (int j = n / 2; j >= i; j--) {
                    System.out.print(" ");
                }
                System.out.print("*");

            } else if (i <= n / 2) {
                count += 2;
                if (n % 2 == 0 && i == n / 2) {
                    count -= 2;
                    for (int j = n / 2; j >= i - 1; j--) {
                        System.out.print(" ");
                    }
                } else {
                    for (int j = n / 2; j >= i; j--) {
                        System.out.print(" ");
                    }
                }
                for (int k = 0; k < count; k++) {
                    System.out.print("*");
                }
            } else {
                count -= 2;
                if (n % 2 == 0) {
                    for (int j = 0; j <= i - n / 2 + 1; j++) {
                        System.out.print(" ");
                    }
                } else {
                    for (int j = 0; j <= i - n / 2; j++) {
                        System.out.print(" ");
                    }
                }
                for (int k = 0; k < count; k++) {
                    System.out.print("*");
                }
            }

            System.out.println();
        }
    }
}
