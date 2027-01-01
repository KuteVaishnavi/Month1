package practice;

//Time: O(n), Space: O(1)
public class MaxMin {
    // Comparing the array's own numbers: use numbers[0]
    // Comparing sums or other calculated values: use Integer.MIN_VALUE

    // In an interview, either is fine as long as you can explain why.
    public static int getMax(int numbers[]) {
        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            max = Math.max(max, numbers[i]);
        }
        return max;

    }

    public static int getMin(int numbers[]) {
        int min = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            min = Math.min(min, numbers[i]);
        }
        return min;

    }

    public static void main(String[] args) {
        int numbers[] = { 24, 23, 56, 99, 78, 53 };
        System.out.println(getMax(numbers));
        System.out.println(getMin(numbers));

    }
}
