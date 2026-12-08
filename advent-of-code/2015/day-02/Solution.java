/*
time java -Xmx64m Solution.java < input.txt
1586300
3737498

________________________________________________________
Executed in  365.62 millis    fish           external
   usr time    1.21 secs      0.00 micros    1.21 secs
   sys time    0.09 secs    772.00 micros    0.09 secs
*/

class Box {

    static final Pattern PATTERN = Pattern.compile(
            "^(\\d{1,3})x(\\d{1,3})x(\\d{1,3})$");

    final int l;
    final int w;
    final int h;

    Box(String line) {
        var matcher = PATTERN.matcher(line);
        if (!matcher.find()) {
            throw new IllegalArgumentException("Failed to parse line '" + line + "'!");
        }
        l = Integer.parseInt(matcher.group(1));
        w = Integer.parseInt(matcher.group(2));
        h = Integer.parseInt(matcher.group(3));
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
