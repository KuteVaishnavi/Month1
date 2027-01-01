package array;

public class Week2_Day8 {
    //Second largest
    //O(n) time and O(1) space
    public static int secondLargest(int num[]){
        int largest=Integer.MIN_VALUE;
        int secLargest=Integer.MIN_VALUE;
        for(int i=0;i<num.length;i++){
            if(largest<num[i]){
                secLargest=largest;
                largest=num[i];
                
            }else if (num[i]!=largest && num[i]>secLargest ){
                secLargest=num[i];
            }
           // return secLargest;
        }
        return secLargest;
        
    }
    public static void main(String[] args){
        int num[]={10,10,5};
        System.out.println(secondLargest(num));
    }
    
}
