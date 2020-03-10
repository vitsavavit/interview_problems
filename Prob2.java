import java.util.ArrayList;
import java.util.Scanner;

public class Prob2 {
    public static String main(String[] args) {
        String s = "";
        ArrayList<String> output = new ArrayList<String>();
        Scanner in = new Scanner(System.in);
        int year = in.nextInt();

        if(year%400 == 0 || year%4 == 0) {
            output.add("true");
        }
        else {
            output.add("false");
        }
        for(int i=0; i<output.size()-1; i++){
             s += output.get(i);
         }
         System.out.print(s);
         return s;
    }
}
