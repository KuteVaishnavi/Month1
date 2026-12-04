import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number: ");
        int n = sc.nextInt();
        int sum = 0;
        while (n > 0) {
            int lastDigit = n % 10;
            sum = sum + lastDigit;
            n = n / 10;

        }
       /*  System.out.print("The sum is: " + sum);// prints the result on same line
        System.out.println("The sum is: " + sum);*/

        System.out.println("The sum is: "+ sum);
        sc.close();
    }
}
