package array.week2_day8;

//O(n) time and O(1) space.
public class MoveZerosToEnd {
    public static void mZE(int num[]) {
        int pos = 0;
        for (int i = 0; i < num.length; i++) {
            if (num[i] != 0) {
                int temp = num[i];
                num[i] = num[pos];
                num[pos] = temp;
                pos++;
            }

        }
    }

    public static void main(String[] args) {
        int num[] = { 2, 0, 3, 1, 0, 5, 6, 8, 0, 9 };
        mZE(num);
        for (int i = 0; i < num.length; i++) {
            System.out.print(num[i] + " ");
        }

    }
}
