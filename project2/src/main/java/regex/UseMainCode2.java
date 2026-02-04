package regex;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Scanner;

public class UseMainCode2 {
    static int sizeOfResultantHashmap(HashMap<Integer,String> map){
        Iterator<Integer> it=map.keySet().iterator();
        while (it.hasNext()){
            int key=it.next();
            if(key%4==0){
                it.remove();
            }
        }
        return map.size();
    }
}
class Main3{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        HashMap<Integer,String > map=new HashMap<>();
        for(int i=0;i<n;i++){
            int key=sc.nextInt();
            sc.nextLine();
            String value=sc.nextLine();
            map.put(key,value);
        }
        System.out.println(UseMainCode2.sizeOfResultantHashmap(map));
    }
}