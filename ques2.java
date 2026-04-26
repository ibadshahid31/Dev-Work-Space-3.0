import java.util.Scanner;

public class ques2 {

    public static int[] toBinaryArray(int num) {
        String binary = Integer.toBinaryString(num);
        int[] arr = new int[binary.length()];

        for (int i = 0; i < binary.length(); i++) {
            arr[i] = binary.charAt(i) - '0';
        }

        return arr;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int num = input.nextInt();

        int[] result = toBinaryArray(num);

        System.out.print("Binary array: ");
        for (int bit : result) {
            System.out.print(bit + " ");
        }
    }
}