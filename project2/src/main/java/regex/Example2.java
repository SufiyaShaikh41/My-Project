package regex;

import java.util.Scanner;

public class Example2 {
    static int validateNumber(String s){
        if(s.matches("\\d{3}-\\d{3}-\\d{4}")){
            return 4;
        }
        return -1;
    }

}
class Main{
    public static void main(String[] args){
        if(Example2.validateNumber("123-456-7895")==4){
            System.out.println("valid number format");
        }else{
            System.out.println("invalid number format");
        }
    }
}
