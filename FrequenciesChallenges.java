import java.io.*;
import java.util.*;

public class FrequenciesChallenges {
    public static int countDigits(int num){
        num=Math.abs(num);
        if(num<10)return 1;
        return 1+countDigits(num/10);
    }

    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int[]arr=new int[n];
        int maxDigit=0;
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();
            int digits=countDigits(arr[i]);
            if(digits>maxDigit){
                maxDigit=digits;
            }
        }
        int[]freq=new int[maxDigit+1];
        for(int i=0;i<n;i++){
            int digits=countDigits(arr[i]);
            freq[digits]++;
        }
       for(int i=1;i<=maxDigit;i++){
           System.out.println(i+" "+freq[i]);
       }
        
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
    }
}