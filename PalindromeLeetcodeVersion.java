import java.util.Scanner;

public class PalindromeLeetcodeVersion{
        public static boolean isPalindrome(int x) {
        if (x < 0) return false;     // negatives are never palindromes

        int original = x;
        int rev = 0;
        while (x > 0) {
            rev = rev * 10 + x % 10;
            x = x / 10;
        }
        return rev == original;
    }
    public static void main(String[] args){
         Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (isPalindrome(n)) {
            System.out.println(n + " is a Palindrome");
        } else {
            System.out.println(n + " is not a Palindrome");
        }

        sc.close();
    }
} 
