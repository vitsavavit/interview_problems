import java.util.ArrayList;
public class Prob4 {
    public static String main(String[] args) {
        String s = "";
        ArrayList<String> output = new ArrayList<String>();
        output.add("\n What different between 'else' and 'finally' in python?");
        output.add("\n");
        output.add("else : สามารถทำเมื่อไม่มีข้อผืดพลาดใดเกิดขึ้นเลย");
        output.add("\n");
        output.add("finally : เป็นคำสั่งสุดท้าย ซึ่งจะทำโดยไม่สนว่าจะมีข้อผิดพลาดใดเกิดขึ้นหรือไม่");
        for(int i=0; i<output.size(); i++){
             s += output.get(i);
         }
         System.out.print(s);
         return s;
    }
}
