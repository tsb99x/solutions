/*
time java -Xmx64m Solution.java < input.txt
17376
172119830406258

________________________________________________________
Executed in  346.28 millis    fish           external
   usr time    1.03 secs    427.00 micros    1.03 secs
   sys time    0.14 secs    275.00 micros    0.14 secs
*/

int indexOfMax(String str) {
    var maxIdx = 0;
    for (var i = 1; i < str.length(); i++) {
        if (str.charAt(i) > str.charAt(maxIdx)) {
            maxIdx = i;
        }
    }
    return maxIdx;
}

long maxJoltageOfN(String line, int n) {
    var jolts = new char[n];
    var maxIdx = -1;
    for (var i = 0; i < n; i++) {
        var start = maxIdx + 1;
        var substr = line.substring(start, line.length() - (n - i - 1));
        maxIdx = start + indexOfMax(substr);
        jolts[i] = line.charAt(maxIdx);
    }
    var str = String.valueOf(jolts);
    return Long.parseLong(str);
}

void main() {
    var lines = Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .toList();
    var sumOfMax2 = lines.stream()
            .mapToLong(str -> maxJoltageOfN(str, 2))
            .sum();
    IO.println(sumOfMax2);
    var sumOfMax12 = lines.stream()
            .mapToLong(str -> maxJoltageOfN(str, 12))
            .sum();
    IO.println(sumOfMax12);
}
