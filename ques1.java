import java.util.Scanner;

public class ques1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int num = input.nextInt();

        String binary = Integer.toBinaryString(num);

        System.out.println("Binary representation: " + binary);
    }
}