import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        
        if (n < 0) {
            System.out.println("factorial is not defined for negative numbers");
        } else {
            int ans = 1;
            for (int i = 1; i <= n; i++) {
                ans = ans * i;

            }
            System.out.println(ans);

        }
        sc.close();
    }
}
