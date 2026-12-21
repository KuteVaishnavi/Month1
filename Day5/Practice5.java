import java.util.Scanner;
public class Practice5 {
    //patterns: square, right triangle, , number triangle
    /*public static void main(String[] args){
        int n=3;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }*/

       /*  public static void main(String[] args){
        int n=3;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }*/

     /*   public static void main(String[] args){
        int n=3;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }*/ 

    //inverted triangle, pyramid, sum of digits
    /*public static void main(String[] args){
        int n=3;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(i);
            }
            System.out.println();
        }
    }*/

   /*  public static void main(String[] args){
        int n=4;
        for(int i=n;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }*/

   /*  public static void main(String[] args){
        int n=4;

        for(int i=1;i<=n;i++){
        for(int j=1;j<=n-i;j++){
            System.out.print(" ");
                
        }  
         for (int j=1;j<=2*i-1;j++){
            System.out.print("*");
         } 
         System.out.println();
          
        }
    }*/

    //sum of digits
   /*  public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int n=sc.nextInt();
        
        int sum=0;
        while(n>0){
            int lastdigit=n%10;
            sum=sum+lastdigit;
            n=n/10;

        }
        System.out.print(sum);
    }*/
    // reverse no, palindrome no, factorial

   /* public static void main(String[] args){
             Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int n=sc.nextInt();

         int rev=0;
        while(n>0){
            int ld=n%10;
             rev=rev*10+ld;
            n=n/10;
        }
        System.out.print(rev);
    }*/ 

       /*  public static void main(String[] args){
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter the no: ");
            
            int n=sc.nextInt();
            int original=n;
             int rev=0;
            while(n>0){
                int ld=n%10;
                rev=rev*10+ld;
                n=n/10;
            }
            System.out.println(rev);
            if(original==rev){
                System.out.println("It is a palindrome no");
            }else{
                System.out.println("It is not a palindrome no");
            }
            
        }*/

        
         /*   public static void main(String[] args){
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter the no: ");
            int n=sc.nextInt();
                
                if(n<0){
                    System.out.print("no can't be negative");
                }else{
                int fact=1;
           for(int i=1;i<=n;i++){
            fact=fact*i;
           }
           System.out.println(fact);
            }
            sc.close();

        }*/ 
       //prime check fibonacci series, count digits

     /*   public static boolean isPrime(int n){
        if(n<=1) return false;
        
        for(int i=2;i*i<=n;i++){
            if(n%i==0){
                return false;
            }
            
        }
        return true;
       }
   public static void main (String[] args){
    Scanner sc=new Scanner (System.in);
    System.out.println("Enter the no: ");
            int n=sc.nextInt();

    if(isPrime(n)){
        System.out.println("The number is prime");
    }else{
        System.out.println("The number is not prime");
    }

   }*/

    //fibonacci series
   
   /*  public static void main (String[] args){
    Scanner sc=new Scanner (System.in);
    System.out.println("Enter the no: ");
    int n=sc.nextInt();

     
    int a=0;
        int b=1;
        for(int i=1;i<=n;i++){
            
            System.out.print(a + " ");
            int next=a+b;
             a=b;
            b=next;


        }
        System.out.println();
        sc.close();
    
    }*/
   //count digits
  /*  public static void main (String[] args){
    Scanner sc=new Scanner (System.in);
    System.out.println("Enter the no: ");
    int n=sc.nextInt();
    int count=0;
    while(n>0){
        n=n/10;
        count++;
    }
    System.out.println(count);
    
}*/

//gcd:Euclid's algo: any no that divides a And b also divides a%b

/*public static void main(String[] args){
      Scanner sc=new Scanner (System.in);
    System.out.println("Enter two numbers: ");
    
    int a=sc.nextInt();
    
    int b=sc.nextInt();

    System.out.println(gcdNumber(48,18));
    sc.close();
   
}
    public static int gcdNumber(int a, int b){
    while(b!=0){
        int temp=b;
        b=a%b;
        a=temp;

        
    }
    return a;
     
   
}*/

 //power of a number, armstrong number
/*public static boolean isarmstrongNumber(int a){
    long sum=0;
    int original=a;
    int d=countNumber(a);
    while(a>0){
        
        
        int lastdigit=a%10;
        sum=sum+powerNumber(lastdigit,d);
        a=a/10;

    }
    return sum==original;
}
public static long powerNumber(int a,int b){
    long result=1;
   for(int i=1;i<=b;i++){
     result=result*a;
   }

    return result;
}
public static int countNumber(int b){
    if (b==0) return 1;
    int count=0;
    while(b>0){
        b=b/10;
        count++;
    }
    return count;
}

 public static void main(String[] args){
   Scanner sc=new Scanner (System.in);
    System.out.println("Enter the number: ");
    
    int a=sc.nextInt();
    
if(isarmstrongNumber(a)){
    System.out.println("armstrong number");
}else{
    System.out.println("not armstrong number");
}
    sc.close();

}*/

//WriteaJavaprogramtogetanumberfromtheuserandprintwhetheritispositive or negative.
/*public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the number");
    int a =sc.nextInt();
    if(a>0){
        System.out.println("The number is positive");
    }else{
        System.out.println("The number is negative");
    }   
}*/

//switch case : day name:

/*public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
   int week= sc.nextInt();

   switch(week){
    case 1: 
        System.out.println("Monday");
        break;

    case 2: 
        System.out.println("Tuesday");
        break;

    case 3: 
        System.out.println("Wednesday");
        break;

    case 4: 
        System.out.println("Thursda");
        break;

    case 5: 
        System.out.println("Friday");
        break;

    case 6: 
        System.out.println("Saturday");
        break;

    case 7: 
        System.out.println("Sunday");
        
    default :
        System.out.println("Invalid case");
   }
}*/

//WriteaJavaprogramthattakesayearfromtheuserandprintwhetherthatyear is a leap year or not

public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the number: ");
    int year=sc.nextInt();

    if ((year %4==0 && year %100 !=0) || (year %400==0)){
        System.out.println("Leap year");
    }else{
        System.out.println("Not Leap year");
    }
    sc.close();

}



}

