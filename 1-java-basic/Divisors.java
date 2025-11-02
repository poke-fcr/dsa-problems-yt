
import java.util.ArrayList;
import java.util.Collections;

// find all divisors of a given number
// example 36
// 1 X 36 = 36
// 2 X 18 = 36
// 3 X 12 = 36
// 4 X 9 = 36
// 6 X 6 = 36
// --------------
// 12 X 3 = 36
// 18 X 2 = 36
// 36 X 1 = 36
// after 6 we will get the same divisors in reverse order
// so we need to find divisors till square root of the number

class Divisors {
    public static void main(String[] args) {
        int x = 36;
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i=1;i< Math.sqrt(x);i++) {
            if(x % i == 0) {
                arr.add(i);
                if(i != x/i){
                    arr.add(x/i);
                }
            }
        }
        Collections.sort(arr);
        System.out.print(arr);

    }
}