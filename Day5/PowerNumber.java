import java.util.Scanner;

public class PowerNumber {
        public static long powerNumber(int x, int y){
            long num=1;
            for(int i=1;i<=y;i++){
                 num=num*2;
            }
            return num;
        }
        public static void main (String[] args){

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        
        int a=sc.nextInt();
        int b=sc.nextInt();

        if(b<0){
           System.out.println("Please enter a power of 0 or more"); 
        }else{
           System.out.println(a + " to the power " + b + " is : " + powerNumber(a,b));
        }
       sc.close();
        
        
}
}
