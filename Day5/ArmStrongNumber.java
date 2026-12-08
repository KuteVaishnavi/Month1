import java.util.Scanner;
public class ArmStrongNumber {

    public static int countDigits(int n){
        if (n==0) return 1;
        int count =0;
        while(n>0){
            count++;
            n=n/10;
        }
        return count;
    }

    public static long power(int a, int b){
        long result=1;
        for(int i=1;i<=b;i++){
            result=result * a;

        }
        return result;
    }

    public static boolean isArmstrong(int n){
        int original=n;
        long sum=0;
        int d=countDigits(n);
        while(n>0){
            int lastDigit= n%10;
            sum=sum+ power(lastDigit, d);
            n=n/10;
        }
        return sum==original;
    }
   public static void main (String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the number: ");
    int n= sc.nextInt();

    System.out.println(n + " has " + countDigits(n) + " digits");
    if(isArmstrong(n)){
        System.out.println(n + " is an armstrong number");
    }else{
        System.out.println(n + " is not an armstrong number");
    }
    sc.close();
   }
   
}
