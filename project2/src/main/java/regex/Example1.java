package regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Example1 {
    public static void main(String[] args){
        //String s="hello world";
        //String pattern="[a-z]+";

        //Pattern pattern1=Pattern.compile(pattern);
        //Matcher matcher=pattern1.matcher(s);

        //System.out.println(matcher.find());

        String age2="24";
        System.out.println(age2.matches("[0-9]+"));

        String name="SUFI";
        System.out.println(name.matches("[A-Z]+"));

        String name1="SUFI";
        System.out.println(name1.matches("[a-z]+"));//bcz all are in capital letters.
        //if we use + its for multi char, otherwise its for single char
        String empId="CtsempId123456";
        System.out.println(empId.matches("[A-Za-z0-9]+"));

        System.out.println("h".matches("[^abc]"));//it is only for one char, it is true for other than abc
        System.out.println("a".matches("[^abc]"));//it is false bcz we are matching with abc
        System.out.println("abc".matches("[^abc]"));
        System.out.println("hello".matches("[hello]"));

        System.out.println("abc".matches("[a-z]{3}"));
        System.out.println("abc".matches("[a-z]{2}"));
        System.out.println("abcd".matches("[a-z]{3,8}"));//here {min char,max char} we can use char upto limit

        System.out.println("123456".matches("[\\d]+"));//for [0-9]=\d
        System.out.println("123456".matches("[0-9]+"));//both are same
        System.out.println("123456".matches("[^0-9]"));//false bcz it matches only for non-numeric

        System.out.println("emp123456_".matches("[\\w]+"));//for [a-zA-Z0-9_] = \w

        System.out.println("ram".matches("^ram.*"));//ram word in start then anything
        System.out.println(empId.matches("^Cts.*"));//first letters must be Cts then remaining
        System.out.println(empId.matches("^.*456$"));//it must be 456 at last
        System.out.println("hello1234hello".matches("^.*(123).*$"));

        System.out.println(empId.matches("\\w+"));
    }
}
