class PrimeNumber {
    public static  void main(String[] argds) {
        int a = 89;
        for(int i=2;i<=Math.sqrt(a);i++) {
            if(a % i == 0) {
                System.err.println("Not a prime");
                return;
            }
        }
        System.out.println("Prime number");
    }
}