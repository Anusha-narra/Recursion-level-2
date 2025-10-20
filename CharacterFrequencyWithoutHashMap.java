import java.io.*;
import java.util.*;

public class CharacterFrequencyWithoutHashMap {
    
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        String str=in.nextLine();
        int freq[]=new int[255];
        char c[]=new char[str.length()];
        int count=0;
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(freq[ch]==0){
                c[count++]=ch;
            }
            freq[ch]++;
        }
        for(int i=0;i<count;i++){
            char ch=c[i];
            System.out.println(ch+" "+freq[ch]);
        }
        
        
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
    }
}