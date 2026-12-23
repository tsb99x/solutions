/*
time java -Xmx64m Solution.java < input.txt
1586300
3737498

________________________________________________________
Executed in  356.86 millis    fish           external
   usr time    1.08 secs    605.00 micros    1.08 secs
   sys time    0.08 secs      0.00 micros    0.08 secs
*/

record Box(int l, int w, int h) {

    static final Pattern PATTERN = Pattern.compile("^(\\d+)x(\\d+)x(\\d+)$");

    Box(String line) {
        var matcher = PATTERN.matcher(line);
        if (!matcher.find()) {
            throw new IllegalArgumentException("Failed to parse line '%s'!".formatted(line));
        }
        this(Integer.parseInt(matcher.group(1)),
                Integer.parseInt(matcher.group(2)),
                Integer.parseInt(matcher.group(3)));
    }

    int calcWrapping() {
        var slack = IntStream.of(l, w, h)
                .sorted()
                .limit(2)
                .reduce(1, (a, b) -> a * b);
        var wrapping = 2 * l * w + 2 * w * h + 2 * h * l;
        return wrapping + slack;
    }

    int calcRibbon() {
        var smallestSides = IntStream.of(l, w, h)
                .sorted()
                .limit(2);
        var length = 2 * smallestSides.sum();
        var bow = l * w * h;
        return length + bow;
    }

}

void main() {
    var boxes = Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .map(Box::new)
            .toList();
    var totalWrapping = boxes.stream()
            .mapToInt(Box::calcWrapping)
            .sum();
    IO.println(totalWrapping);
    var totalRibbon = boxes.stream()
            .mapToInt(Box::calcRibbon)
            .sum();
    IO.println(totalRibbon);
}
