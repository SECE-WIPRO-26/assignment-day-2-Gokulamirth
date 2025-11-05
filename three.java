import java.util.Scanner;

public class three {
    // Function to return last digit of a number (always positive)
    static int getLastDigit(int n) {
        return Math.abs(n % 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int result = getLastDigit(num);
        System.out.println("Last Digit: " + result);
    }
}
