package regex;

public class UserMainCode1 {
    static int validatePassword(String input){
        if(input.matches("^(?=.*[0-9])(?=.*#@$).{6,20}$")){
            return 1;
        }
        return -1;
    }
}
class Main1{
    public static void main(String[] args){
        if(UserMainCode1.validatePassword("sufiyas@16")==1){
            System.out.println("valid password");

        }else {
            System.out.println("invalid");
        }
    }
}