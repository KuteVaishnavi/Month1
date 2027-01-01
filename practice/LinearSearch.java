package practice;

public class LinearSearch {
    public static int linearSearch(int numbers[], int key) {
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == key) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int numbers[] = { 4, 3, 6, 100, 34, 97, 87 };
        int index = linearSearch(numbers, 100);
        if (index == -1) {
            System.out.println("not found");
        } else {
            System.out.println("found at index: " + index);
        }
    }
}
