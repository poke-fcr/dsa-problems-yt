
import java.util.Scanner;

class PalindromeString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String reverseInput = "";
        for(int i=0;i<input.length();i++) {
            reverseInput += input.charAt(input.length() - i - 1);
        }
        if(reverseInput.equals(input)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");

        }
    }
}