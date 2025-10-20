import java.io.*;
import java.util.*;

public class ReverseandAddtoMakeaPalindrome {
    public static int reverse(int n){
    int rev=0;
    while(n!=0){
      int r=n%10;
        rev=rev*10+r;
        n=n/10;
    }
        return rev;
    }
    public static boolean cp(int n){
        int rev=reverse(n);
        return n==rev;
    } 
    public static void revaddpali(int n){
        if(cp(n)){
            System.out.println("Given Number is already a palindrome");
        }
        else{
            while(!cp(n)){
                int rev=reverse(n);
                int sum=n+rev;
          System.out.println(n+" + "+rev+" = "+sum);
         n=sum;
           }
        }
    }
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        revaddpali(n);
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
    }
}