import java.io.*;
import java.util.*;

public class RankTheScores {

    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int num=in.nextInt();
        int arr[]=new int[num];
        for(int i=0;i<num;i++){
            arr[i]=in.nextInt();
        }
        for(int i=0;i<num;i++){
            if(arr[i]>=86&&arr[i]<=100){
                System.out.print(1+" ");
            }
            else if(arr[i]>=66&&arr[i]<=85){
                System.out.print(2+" ");
            }
            else if(arr[i]>=51&&arr[i]<=65){
                System.out.print(3+" ");
            }
            else if(arr[i]>=36&&arr[i]<=50){
                System.out.print(4+" ");
            }
            else if(arr[i]<=35){
                System.out.print(5+" ");
            }
        }
        
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
    }
}