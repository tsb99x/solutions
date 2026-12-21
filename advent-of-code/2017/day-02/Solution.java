/*
time java -Xmx64m Solution.java < input.txt
51139
272

________________________________________________________
Executed in  346.99 millis    fish           external
   usr time    1.16 secs    605.00 micros    1.16 secs
   sys time    0.06 secs    159.00 micros    0.06 secs
*/

void main() {
    var rows = Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .map(line -> line.split("\\s+"))
            .toList();
    var subChecksum = rows.stream()
            .mapToInt(parts -> {
                var stats = IntStream.range(0, parts.length)
                        .map(i -> Integer.parseInt(parts[i]))
                        .summaryStatistics();
                return stats.getMax() - stats.getMin();
            })
            .sum();
    IO.println(subChecksum);
    var divChecksum = rows.stream()
            .mapToInt(parts -> {
                for (var i = 0; i < parts.length; i++) {
                    var a = Integer.parseInt(parts[i]);
                    for (var j = i + 1; j < parts.length; j++) {
                        var b = Integer.parseInt(parts[j]);
                        var max = Math.max(a, b);
                        var min = Math.min(a, b);
                        if (max % min == 0) {
                            return max / min;
                        }
                    }
                }
                throw new IllegalStateException("No evenly divisible pair found!");
            })
            .sum();
    IO.println(divChecksum);
}
