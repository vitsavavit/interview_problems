import java.util.ArrayList;
import java.util.Scanner;

public class Prob3v1 {
    public static String main(String[] args) {
        String s = "";
        ArrayList<String> output = new ArrayList<String>();
       Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        for (int i = 0; i<=n; i++) {
            for (int j = 0; j<i; j++) {
                output.add("*");
            }
            output.add("\n");
        }
        for(int i=0; i<output.size()-1; i++){
             s += output.get(i);
         }
         System.out.print(s);
         return s;
    }
}
