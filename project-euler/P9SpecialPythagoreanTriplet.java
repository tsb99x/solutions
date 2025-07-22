package euler;

// https://projecteuler.net/problem=9

public class P9SpecialPythagoreanTriplet {

    public static void main(String[] args) {
        System.out.println(solution()); // 31875000
    }

    static long solution() {
        for (long a = 1; a < 1000; a++) {
            for (long b = a + 1; b < 1000; b++) {
                // FIXME : c = 1000 - a - b, no need to loop this over
                for (long c = b + 1; c < 1000; c++) {
                    if (a * a + b * b == c * c && a + b + c == 1000) {
                        return a * b * c;
                    }
                }
            }
        }
        return 0;
    }

}
