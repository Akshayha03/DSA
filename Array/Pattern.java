package Array;
import java.util.Scanner;   

public class Pattern{
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       int spaces = 0;
       int stars = 0;
       for(int i=0;i<2*n-1;i++){
           if(i<n){
                spaces = n-i-1;
                stars = 2*i+1;
           }else {
               spaces = i-n+1; 
               stars = 2*n-1-(2*i - 2*n)-2; 
           }
           for(int j=0;j<2*n-1;j++){
               while(j<spaces){
                   System.out.print(" ");
                   j++;
               }
               while(stars!=0){
                   System.out.print("X");
                   j++;
                   stars--;
               }
               while(j<2*n-1){
                   System.out.print(" ");
                   j++;
               }
              
           }
           System.out.println();
       }
    }
}