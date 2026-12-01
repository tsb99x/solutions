/*
time java -Xmx64m Part1.java
831600

________________________________________________________
Executed in    1.05 secs    fish           external
   usr time    1.86 secs  673.00 micros    1.86 secs
   sys time    0.05 secs  302.00 micros    0.05 secs
*/

void main() {
    var house = IntStream.iterate(1, i -> i + 1)
            .filter(n -> {
                var presentsCount = IntStream.rangeClosed(1, (int) Math.sqrt(n))
                        .filter(x -> n % x == 0)
                        .mapMulti((x, next) -> {
                            next.accept(x);
                            var div = n / x;
                            if (div != x) {
                                next.accept(div);
                            }
                        })
                        .sum();
                presentsCount *= 10;
                return presentsCount >= 36_000_000;
            })
            .findFirst()
            .orElseThrow();
    IO.println(house);
}
