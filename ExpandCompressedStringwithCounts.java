import java.io.*;
import java.util.*;

public class ExpandCompressedStringwithCounts {
    public static String exp(String s){
        StringBuilder res=new StringBuilder();
        int i=0;
        while(i<s.length()){
            char ch=s.charAt(i++);
            StringBuilder d=new StringBuilder();
            while(i<s.length()&&Character.isDigit(s.charAt(i))){
                d.append(s.charAt(i++));
            }
            int count=Integer.parseInt(d.toString());
                for(int j=0;j<count;j++){
                    res.append(ch);
                }
        }
            return res.toString();
        }
    
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        String s=in.nextLine();
        System.out.println(exp(s));
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
    }
}