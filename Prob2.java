
import java.util.Scanner;

public class Prob2 {
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);
        int year = in.nextInt();

        if(year%400 == 0 || year%4 == 0) {
            System.out.print(true);
        }
        else {
            System.out.print(false);
        }
    }
}
