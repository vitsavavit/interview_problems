
import java.util.Scanner;

public class Prob3v2 {
    public static void main(String[] args) {
        
       Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        for (int i = n-1; i>=0; i--) {
            for (int j = 0; j<i; j++) {
                System.out.print(' ');
            }
            for (int k = 0; k<n-i; k++) {
                System.out.print('*');
            }
            System.out.println();
        }
    }
}
