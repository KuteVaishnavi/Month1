package strings;

public class Equals {
   
    public static void main(String[] args){
        String s="Tony";
        String s2="Tony";
        String s1=new String("Tony");

        if (s==s1){
            System.out.println("Strings are equal");
        }else{
            System.out.println("Strings are not equal");
        }

        //if we wanna compare two strings on the basis of its value
         if (s.equals(s1)){
            System.out.println("Strings are equal");
        }else{
            System.out.println("Strings are not equal");
        }


         if (s==s2){
            System.out.println("Strings are equal");
        }else{
            System.out.println("Strings are not equal");
        }


    }
}
