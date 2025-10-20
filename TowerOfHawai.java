import java.io.*;
import java.util.*;

public class TowerOfHawai {
    public static void toh(int n,char sour,char aux,char dest){
        if(n==1){
            System.out.println("Move disk 1 from "+sour+" to "+dest);
            return;
        }
        toh(n-1,sour,dest,aux);
        System.out.println("Move disk "+n+" from "+sour+" to "+dest);
        toh(n-1,aux,sour,dest);
    }
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        toh(n,'A','B','C');
        
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
    }
}
