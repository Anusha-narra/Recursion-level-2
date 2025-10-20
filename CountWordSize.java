import java.io.*;
import java.util.*;

public class CountWordSize {
   
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        String s=in.nextLine();
        String word[]=s.split(" ");
        int size1=0;
        int size2=0;
        int size3=0;
        for(String words:word){
             int len=words.length();
              if(len==1){
                  size1++;
              }
              else if(len==2){
                  size2++;
              }
              else if(len==3){
                  size3++;
              }
          }
        
        System.out.println("Size 1 = "+size1);
        System.out.println("Size 2 = "+size2);
        System.out.println("Size 3 = "+size3);
        
        
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
    }
}