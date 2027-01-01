package practice;

//Time: O(n), Space: O(1)
public class ReverseArray {
    public static void revArray(int numbers[]) {
        int start = 0;
        int end = numbers.length - 1;

        while (start < end) {
            int temp = numbers[start];
            numbers[start] = numbers[end];
            numbers[end] = temp;

            start++;
            end--;

        }
    }

    public static void main(String[] args) {
        int numbers[] = { 4, 3, 6, 100, 34, 97, 87 };
        revArray(numbers);

        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }

    }
}
