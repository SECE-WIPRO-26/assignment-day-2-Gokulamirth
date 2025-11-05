import java.util.Scanner;

public class four {
    // Function to return second last digit or -1 if not exists
    static int getSecondLastDigit(int n) {
        n = Math.abs(n);
        if (n < 10) return -1; // single-digit number
        return (n / 10) % 10;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int result = getSecondLastDigit(num);
        System.out.println("Second Last Digit: " + result);
    }
}
