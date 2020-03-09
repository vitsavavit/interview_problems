import java.util.Scanner;

public class Prob5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        boolean primecheck = false;
        if (n >= 2) {
            for (int i = 2; i < n; i++) {
                primecheck = true;
                for (int j = 2; j < i; j++) {
                    if (i != j && i % j == 0) {
                        primecheck = false;
                    }
                }
                if (primecheck) {
                    System.out.print(i + " ");
                }
            }
        }
    }
}
