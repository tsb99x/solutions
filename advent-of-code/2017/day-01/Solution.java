/*
time java -Xmx64m Solution.java < input.txt
1049
1508

________________________________________________________
Executed in  316.64 millis    fish           external
   usr time    1.09 secs      0.00 micros    1.09 secs
   sys time    0.04 secs    746.00 micros    0.04 secs
*/

int sumDigitsOnMatch(String line, int idxOffset) {
    var doubled = line + line;
    return IntStream.range(0, line.length())
            .filter(i -> doubled.charAt(i) == doubled.charAt(i + idxOffset))
            .map(i -> doubled.charAt(i) - '0')
            .sum();
}

void main() {
    var line = IO.readln();
    IO.println(sumDigitsOnMatch(line, 1));
    IO.println(sumDigitsOnMatch(line, line.length() / 2));
}
