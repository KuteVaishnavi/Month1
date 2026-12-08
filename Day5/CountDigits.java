
import java.util.Scanner;
public class CountDigits {
    public static int countDigits(int x){
        if (x==0) return 1;
         int count=0;
        while(x>0){
            count=count+1;
            x=x/10;
            
        }
        return count;
    }
    public static void main (String[] args){

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        
        int num=sc.nextInt();
       
        System.out.println(countDigits(num));
        sc.close();
        
}
}