import java.util.Scanner;
public class ReverseNumber {
    //input: 1234 output: 4321
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n= sc.nextInt();
        int rev=0;
        while(n>0){
            int lastDigit=n % 10;
            rev=rev * 10+ lastDigit;
            n=n/10;
        }
        System.out.println("The reverse of a number is: " + rev);
        sc.close();
    }
}
