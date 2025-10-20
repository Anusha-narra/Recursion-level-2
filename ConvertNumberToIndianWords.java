import java.io.*;
import java.util.*;

public class ConvertNumberToIndianWords {
    static String[] units={
        "","One","Two","Three","Four","Five","Six","Seven","Eight","Nine","Ten","Eleven","Twelve","Thirteen","Fourteen","Fifteen","Sixteen","Seventeen","Eighteen","Nineteen"};
    static String[]tens={"","","Twenty","Thirty","Forty","Fifty","Sixty","Seventy","Eighty","Ninety"};
    static String convert(int n){
        if(n==0)return "Zero";
        if(n>=10000000)return convert(n/10000000)+"Crore"+convert(n%10000000);
        if(n>=100000)return convert(n/100000)+"Lakh"+convert(n%100000);
        if(n>=1000)return convert(n/1000)+"Thousand"+convert(n%1000);
        if(n>=100)return convert(n/100)+" Hundred"+(n%100!=0? convert(n%100):"");
        if(n>=20)return tens[n/10]+(n%10!=0? " "+units[n%10]:"");
        return units[n];
    }

    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int N=in.nextInt();
        if(N!=0){
        System.out.println(convert(N).trim());
        }
        
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
    }
}
