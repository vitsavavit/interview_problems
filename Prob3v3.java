
import java.util.Scanner;

public class Prob3v3 {
    public static void main(String[] args) {
        
       Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        for (int i=0; i<n; i++) 
        { 
            for (int j=n-i; j>1; j--) 
            { 
                System.out.print(" "); 
            } 
            if(i == 0)
                    System.out.print("*");
            else{
                System.out.print("*");
                for (int j=0; j<2*i-1; j++ ) 
                { 
                    System.out.print(" ");
                }
                System.out.print("*");
            }
            System.out.println(); 
        } 
    }
}
