package regex;

import java.util.Scanner;

public class UserMainCode {
    static String getMiddleChars(String input){
        int len=input.length();
        int mid=len/2;

        return input.substring(mid-1,mid+1);

    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String input=sc.nextLine();

        System.out.println(UserMainCode.getMiddleChars(input));

    }

}