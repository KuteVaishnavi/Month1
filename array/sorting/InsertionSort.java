package array.sorting;
//Time: O(n²) in the worst case (array in reverse order), 
// O(n) in the best case (already sorted). Space: O(1).
public class InsertionSort {
    public static void insertionS(int arr[]) {
        for (int i = 1; i < arr.length; i++) {
            int curr = arr[i];
            int prev = i - 1;
            // finding out the correct pos to insert
            while (prev >= 0 && arr[prev] > curr) { // arr[prev]<curr: prints arr dec fashion
                arr[prev + 1] = arr[prev];
                prev--;
            }
            // insertion
            arr[prev + 1] = curr;
        }
    }

    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args) {
        int arr[] = { 3, 2, 4, 5, 1 };
        insertionS(arr);
        printArr(arr);
    }

}