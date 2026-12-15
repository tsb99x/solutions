/*
time java -Xmx64m Solution.java < input.txt
869
1544

________________________________________________________
Executed in  374.30 millis    fish           external
   usr time    1.26 secs      0.00 micros    1.26 secs
   sys time    0.07 secs    589.00 micros    0.07 secs
*/

record Triangle(int a, int b, int c) {

    boolean isValid() {
        return a + b > c
                && b + c > a
                && c + a > b;
    }

}

int[] splitToInts(String line) {
    var sides = line.trim().split("\\s+");
    return Arrays.stream(sides)
            .mapToInt(Integer::parseInt)
            .toArray();
}

void main() {
    var lines = Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .toList();
    var countHorizontally = lines.stream()
            .map(s -> {
                var l0 = splitToInts(s);
                return new Triangle(l0[0], l0[1], l0[2]);
            })
            .filter(Triangle::isValid)
            .count();
    IO.println(countHorizontally);
    var countVertically = lines.stream()
            .gather(Gatherers.windowFixed(3))
            .flatMap(w -> {
                var l0 = splitToInts(w.get(0));
                var l1 = splitToInts(w.get(1));
                var l2 = splitToInts(w.get(2));
                return Stream.of(
                        new Triangle(l0[0], l1[0], l2[0]),
                        new Triangle(l0[1], l1[1], l2[1]),
                        new Triangle(l0[2], l1[2], l2[2]));
            })
            .filter(Triangle::isValid)
            .count();
    IO.println(countVertically);
}
