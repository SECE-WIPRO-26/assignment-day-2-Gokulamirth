import java.util.Scanner;

public class two {
    // Function to check if the number is odd
    static int isOdd(int n) {
        if (n % 2 != 0)
            return 2;
        else
            return 1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int result = isOdd(num);
        System.out.println("Output: " + result);
    }
}
