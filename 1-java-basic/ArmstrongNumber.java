class ArmsstrongNumber {
    // a number is said to be an armstrong number if the power(n, length of number) of all digits adds to the number itself
    public static void main(String[] args) {
        int inputNumber = 1634;
        int result = 0;
        int x = inputNumber;
        int length = (inputNumber + "").length();
        while(x > 0) {
            int n = x % 10;
            x = x / 10;
            // result = n * n * n;
                        System.err.println("n " + n);
            result += (int) Math.pow(n, length);
            System.err.println(result);
        }
        if(result == inputNumber) {
            System.out.println("Armstrong number");
        } else {
            System.out.println("Not an armstrong number");
        }

    }
}