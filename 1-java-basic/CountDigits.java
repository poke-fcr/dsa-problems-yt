
class CountDigits {

    public static void main(String args[]) {
        System.err.println("hello");
        // Scanner scanner = new Scanner(System.in);
        // int x = scanner.nextInt();
        int count = 0, x = 123;
        while (x > 0) {
            x = x / 10;
            count++;
        }
        System.out.println(count);
    }
}
