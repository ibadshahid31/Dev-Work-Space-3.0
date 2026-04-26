import java.util.Scanner;

public class ques3 {

    public static String toBinaryStringCustom(int num) {
        return Integer.toBinaryString(num);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int num = input.nextInt();

        String binary = toBinaryStringCustom(num);

        System.out.println("Binary string: " + binary);
    }
}