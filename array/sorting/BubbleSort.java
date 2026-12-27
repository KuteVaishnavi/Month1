package array.sorting;
//import java.util.*;
//tc : O(n2)
public class BubbleSort {
    public static void bubble(int numbers[]){
        int swap=0;
        for(int i=0;i<numbers.length-1;i++){
            for(int j=0;j<numbers.length-1-i;j++){
                if(numbers[j]>numbers[j+1]){
                 int temp=numbers[j];
                numbers[j]=numbers[j+1];
                numbers[j+1]=temp;
                swap++;

            }
           
        }  
    }
     if(swap<1){
                System.out.println("Array is sorted");
            }else{
                System.out.println("Array is not sorted");
            }
        
    }
    public static void printArr(int numbers[]){
        for(int i=0;i<numbers.length;i++){
            System.out.print(numbers[i]+ " ");
        }
        System.out.println();
    }
    public static void main(String[] args){
        int numbers[]={1,2,3,4,5};
        bubble(numbers);
        printArr(numbers);

    }
}
