package practice;

import java.util.*;

public class Week1_Day6 {
    // array max/min, linear search, reverse an array

    public static int arrmax(int numbers[]) {
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < numbers.length; i++) {
            max = Math.max(max, numbers[i]);
        }
        return max;
    }

    // 2nd method : use this one
    public static int getLargest(int numbers[]) {

        int largest = Integer.MIN_VALUE;

        for (int i = 1; i < numbers.length; i++) {
            if (largest < numbers[i]) {
                largest = numbers[i];

            }

        }
        return largest; // largest
    }

    // use this if you want index i
    public static int maxIndex(int numbers[]) {

        // int largest=Integer.MIN_VALUE;
        int index = 0;
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[index] < numbers[i]) {
                // largest=numbers[i];
                index = i;
            }

        }
        return index; // largest
    }

    public static void main(String[] args) {
        int numbers[] = { 98, 100, 99 };
        System.out.println(arrmax(numbers));
        System.out.println(maxIndex(numbers));
        System.out.println(getLargest(numbers));
    }
}
