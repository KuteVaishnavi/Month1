package array;

import java.util.*;

public class Arrays {
    /*
     * public static void update(int marks[], int nonChangable){
     * nonChangable=10;
     * for(int i=0;i<marks.length;i++){
     * marks[i]=marks[i]+1;
     * }
     * 
     * }
     * public static void main(String [] args){
     * int marks[]= {98, 99, 100};
     * int nonChangable=5;
     * update(marks, nonChangable);
     * System.out.println(nonChangable);
     * 
     * 
     * //print our marks
     * for(int i=0;i<marks.length;i++){
     * System.out.print(marks[i] + " ");
     * }
     * System.out.println();
     * 
     * }
     */

    // find the index of an element in the given array
    // linear search
    /*
     * public static int linearSearch(String str[], String strkey) {
     * for (int i = 0; i < str.length; i++) {
     * if (str[i].equals(strkey) ) {
     * return i;
     * }
     * }
     * return -1;
     * }
     * 
     * public static void main(String[] args) {
     * int numbers[] = { 22, 98, 77, 56, 45, 89, 1000, 88, 65, 47 };
     * String str[] = { "dosa", "samosa", "idli", "shwarma", "chhat" };
     * int key = 45;
     * //String strkey="pizza";
     * String strkey = new String("samosa");
     * int index = linearSearch(str, strkey);
     * 
     * if (index == -1) {
     * System.out.println("not found");
     * 
     * } else {
     * System.out.println("String is at index: " + index);
     * }
     * }
     */

    // largest in an array - TC: O(n)
    /*
     * public static int largest(int number[]) {
     * int largest = number[0];//Integer.MIN_VALUE;
     * int smallest =number[0]; //Integer.MAX_VALUE;
     * 
     * for (int i = 0; i < number.length; i++) {
     * if (number[i] > largest) {
     * largest = number[i];
     * }
     * if (number[i] < smallest) {
     * smallest = number[i];
     * }
     * 
     * }
     * System.out.println("smallest number is: " + smallest);
     * return largest;
     * 
     * }
     * 
     * public static void main(String[] args) {
     * int number[] = { 3, 2, 5, 9, 7, 15, 10000, 34, 999 };
     * System.out.println(largest(number));
     * 
     * }
     */

    // binary search code - index of a number find - O(log n): tc
    /*
     * public static int binary_search(int number[],int key){
     * 
     * int start=0;
     * int end=number.length-1;
     * 
     * while(start<=end){
     * int mid=(start+end)/2;
     * if(key==number[mid]){ // found
     * return mid;
     * }
     * else if(key<number[mid]){ //left
     * end=mid-1;
     * }else{ //right
     * start=mid+1;
     * }
     * }
     * return -1;
     * 
     * }
     * public static void main(String[] args){
     * int number[]={2,6,8,10,12,15,17,40};
     * int key=40;
     * System.out.println("index for key is: " + binary_search(number,key));
     * }
     */

    // reverse an array : TC=O(n) sc=O(1)
    /*
     * public static void reverseArray(int numbers[]){
     * int first=0;
     * int last=numbers.length-1;
     * 
     * while(first<last){
     * //swap
     * int temp=numbers[last];
     * numbers[last]=numbers[first];
     * numbers[first]=temp;
     * first++;
     * last--;
     * 
     * }
     * 
     * }
     * public static void main(String[] args){
     * int numbers[]={2,3,4,5,6,7,8,12,1,4,16,18};
     * reverseArray(numbers);
     * 
     * //print
     * for(int i=0;i<numbers.length;i++){
     * System.out.print(numbers[i]+ " ");
     * }
     * System.out.println();
     * 
     * }
     */

    // Day 6: Array: max/min => TC: O(n) sc: O(1)
    /*
     * public static void main(String[] args) {
     * int numbers[] = { 45, 22, 98, 10, 77 };
     * int max = numbers[0];
     * int min = numbers[0];
     * 
     * for (int i = 1; i < numbers.length; i++) {
     * if (numbers[i] > max) {
     * max = numbers[i];
     * }
     * if (numbers[i] < min) {
     * min = numbers[i];
     * }
     * }
     * System.out.println("Max: " + max);
     * System.out.println("Min: " + min);
     * }
     */

    // linear search: Time: O(n), Space: O(1)
    /*
     * public static int linearSearch(int numbers[], int key) {
     * for (int i = 0; i < numbers.length; i++) {
     * if (numbers[i] == key) {
     * return i;
     * }
     * }
     * return -1;
     * }
     * 
     * public static void main(String[] args) {
     * int numbers[] = { 22, 98, 77, 56, 45 };
     * System.out.println("Index: " + linearSearch(numbers, 56));
     * }
     * 
     */

    // pairs in an array: tc: O(n2) (nested for loop)
    /*
     * public static void pairs(int numbers[]){
     * for(int i=0;i<numbers.length;i++){
     * int curr=numbers[i];
     * for(int j=i+1;j<numbers.length;j++){
     * System.out.print("(" + curr+ "," + numbers[j] + ") ");
     * }
     * System.out.println();
     * }
     * }
     * public static void main(String[] args){
     * int numbers[]={2,3,4,5,6};
     * pairs(numbers);
     * }
     */

    // print subarrays: a continuous part of array: tc=O(n3) sc: O(1)
    /*for every starting place (i)
    for every ending place from there (j)
        print everything between them (k)
        count it (ts++)*/

   /*  public static void printSubarrays(int numbers[]) {
        int ts=0;

        for (int i = 0; i < numbers.length; i++) {
            int start = i;
            for (int j = i; j < numbers.length; j++) {
                int end = j;
                for (int k = start; k <= end; k++) {
                    System.out.print(numbers[k] + " ");
                    
                }
                ts++;
                System.out.println();
            }
            System.out.println();

        }
        System.out.println("total subarrays: "+ ts);

    }
    public static void main(String[] args) {
        int numbers[] = { 2, 4, 6, 8, 10 };
        printSubarrays(numbers);

    }
        */

    //max and min sum from all subarrays tc: O(n3) sc:O(1)
   /*  public static void max_sum_subarrays(int numbers[]){
        
        int currSum=0;
        int maxSum= Integer.MIN_VALUE;
        for(int i=0;i<numbers.length;i++){
            
            for(int j=i;j<numbers.length;j++){
                currSum=0;
                for(int k=i;k<=j;k++){ //print
                    //subarray sum
                    currSum+=numbers[k];
                }
                System.out.println(currSum);
                    if(maxSum<currSum){
                        maxSum=currSum;
                    }
                }
            }
            System.out.println("max sum= "+ maxSum);
        }
    
    public static void main(String[] args){
        //int numbers[] = { 2, 4, 6, 8, 10 };
        int numbers[]={1,-2,6,-1,3};
        max_sum_subarrays(numbers);
    }
*/

//max subarray sum- (prefix sum): tc: O(n2)
/*public static void maxSubArraySum(int numbers[]){
   int prefix[]=new int[numbers.length];
   int maxSum=Integer.MIN_VALUE;
   int currSum=0;

prefix[0]=numbers[0];
//calculate prefix array
for(int i=1;i<prefix.length;i++){
    prefix[i]=prefix[i-1]+ numbers[i];
}

for(int i=0;i<numbers.length;i++){
    for(int j=i;j<numbers.length;j++){
        currSum=i==0? prefix[j] : prefix[j]-prefix[i-1];
        if(maxSum<currSum){
            maxSum=currSum;
        }

    }
}
System.out.println("max sum : "+ maxSum);
}
public static void main(String[] args){
int numbers[]={2,4,6,8,10};
maxSubArraySum(numbers);
}
*/

//max subarray sum III : Kadane's algo : tc=O(n) sc=O(1)
/*public static void maxSubArraySum(int numbers[]){
    int currSum=0;
    int ms=Integer.MIN_VALUE;
for(int i=0;i<numbers.length;i++){
    currSum=currSum+numbers[i];
    ms=Math.max(currSum, ms);
if(currSum<0){
    currSum=0;
}


}
System.out.println("max subarray sum is:"+ ms);
}
public static void main(String[] args){
int numbers[]={-2,-3,-4,-1,-2,-1,-5,-3};
maxSubArraySum(numbers);
}
 */

//trapped rainwater : tc=O(n) sc=O(n), bcz 2 extra arrays
/* 
public static int trappedRainwater(int height[]){
//leftmax 
int n=height.length;
int leftmax[]=new int [n];
leftmax[0]=height[0];
for(int i=1;i<n;i++){
    leftmax[i]=Math.max((leftmax[i-1]),height[i]);
}
//rightmax 
int rightmax[]=new int [n];
rightmax[n-1]=height[n-1];
for(int i=n-2;i>=0;i--){
rightmax[i]=Math.max(rightmax[i+1],height[i]);
}
//min(leftmax,rightmax)=water level
int trappedwater=0;
for(int i=0;i<n;i++){
int waterlevel=Math.min(leftmax[i],rightmax[i]);

//trapped water: waterlevel-height[i]
trappedwater+=waterlevel-height[i];
}
return trappedwater;
}
public static void main(String[] args){
int height[]={4,2,0,6,3,2,5};
System.out.println(trappedRainwater(height));
}

*/

//buy and sell stocks
/*public static int buyAndSellStocks(int prices[]){
    int buyPrice= Integer.MAX_VALUE;
    int maxProfit=0;

    for(int i=0;i<prices.length;i++){
        if(buyPrice<prices[i]){//profit
            int profit=prices[i]- buyPrice; //today's profit
            maxProfit=Math.max(maxProfit, profit);
        }else{
            buyPrice=prices[i];
        }
    }
    return maxProfit;
}
public static void main(String[] args){
int prices[]={7,1,5,3,6,4};
System.out.println(buyAndSellStocks(prices));
}*/


}
