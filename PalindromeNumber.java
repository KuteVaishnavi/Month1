import java.util.Scanner;

public class PalindromeNumber { // indentation of code: shift+ option + F
    /*
     * input 121: Palindrome
     * 123: not a Palindrome
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number: ");
        int n = sc.nextInt();
        int original = n;
        int rev = 0;
        while (n > 0) {

            int lastDigit = n % 10;
            rev = rev * 10 + lastDigit;
            n = n / 10;

        }
        if (original == rev) {
            System.out.println(original + " is a palindrome number");
        } else {
            System.out.println(original + " is not a palindrome number");
        }

        sc.close();

    }
}
