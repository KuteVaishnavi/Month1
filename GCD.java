import java.util.Scanner;
public class GCD {

    public static int gcdNumber(int a, int b){
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        System.out.println("Enter the number");
        int x=sc.nextInt();
        int y=sc.nextInt();

        System.out.println(gcdNumber(x,y));
        sc.close();
    }
    
}
