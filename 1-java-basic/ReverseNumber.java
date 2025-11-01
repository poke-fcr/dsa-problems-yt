
import java.util.Scanner;

class ReverseNumber {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int reverseNumber = 0;
        while (x > 0) {
            reverseNumber *= 10;
            reverseNumber = reverseNumber + x % 10;
            x = x / 10;
        }

        System.out.println(reverseNumber);
    }
}
