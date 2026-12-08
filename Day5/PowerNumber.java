import java.util.Scanner;

public class PowerNumber {
        public static int powerNumber(int x, int y){
            int num=1;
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
       
        System.out.println(powerNumber(a,b));
        sc.close();
        
}
}
