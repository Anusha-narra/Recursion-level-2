import java.io.*;
import java.util.*;

public class SortAllCharactersString {

    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        String str=in.nextLine();
        int freq[]=new int[256];
        for(char ch:str.toCharArray()){
            freq[ch]++;
        }
        StringBuilder sorted=new StringBuilder();
        for(int i=0;i<256;i++){
           while(freq[i]>0){
               sorted.append((char) i);
                freq[i]--;
            }
        }
        System.out.println(sorted.toString());
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
    }
}