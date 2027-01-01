package array.week2_day8;
//check if array is sorted: O(n) time and O(1) space.
public class SortArray {
    public static boolean isSorted(int nums[]){
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]>nums[i+1] ){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        int nums[]={23,45,12,25,67,89,122};
        if(isSorted(nums)){
            System.out.println("array is sorted");
        }else{
            System.out.println("array is not sorted");
        }
    }
}
