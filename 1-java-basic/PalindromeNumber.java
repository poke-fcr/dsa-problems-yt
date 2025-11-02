
import java.util.Scanner;

class PalindromeNumber {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int inputNumber = sc.nextInt();
        int x = inputNumber;
        int reverseNumber = 0;
        while (x > 0) {
            reverseNumber *= 10;
            reverseNumber = reverseNumber + x % 10;
            x = x / 10;
        }
        if(reverseNumber == inputNumber) {
                System.out.println("Palindrome");

        } else {
            System.out.print("Not a palindrome");
        }

    }
}
