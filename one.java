import java.util.Scanner;

public class one {
    // Function to check if the number is even
    static int isEven(int n) {
        if (n % 2 == 0)
            return 2;
        else
            return 1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int result = isEven(num);
        System.out.println("Output: " + result);
    }
}
