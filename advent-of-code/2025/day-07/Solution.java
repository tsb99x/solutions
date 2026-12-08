/*
time java -Xmx64m Solution.java < input.txt
1615
43560947406326

________________________________________________________
Executed in  325.41 millis    fish           external
   usr time  991.64 millis  602.00 micros  991.04 millis
   sys time   88.19 millis    0.00 micros   88.19 millis
*/

class Counters {
    long splits;
    long timelines;
}

Counters countSplitsAndTimelines(List<String> lines) {
    var results = new Counters();
    var lineWidth = lines.getFirst().length();
    var source = lines.getFirst().indexOf('S');
    var prev = new long[lineWidth];
    prev[source] = 1;
    for (var row = 1; row < lines.size(); row++) {
        var curr = new long[lineWidth];
        var line = lines.get(row);
        for (var col = 0; col < line.length(); col++) {
            if (prev[col] > 0) {
                if (line.charAt(col) == '^') {
                    curr[col - 1] += prev[col];
                    curr[col + 1] += prev[col];
                    results.splits++;
                } else {
                    curr[col] += prev[col];
                }
            }
        }
        prev = curr;
    }
    for (var w : prev) {
        results.timelines += w;
    }
    return results;
}

void main() {
    var lines = Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .toList();
    var results = countSplitsAndTimelines(lines);
    IO.println(results.splits);
    IO.println(results.timelines);
}
