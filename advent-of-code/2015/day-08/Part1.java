/*
time java -Xmx64m Part1.java < input.txt
1371

________________________________________________________
Executed in  340.03 millis    fish           external
   usr time    1.07 secs    548.00 micros    1.07 secs
   sys time    0.10 secs    238.00 micros    0.10 secs
*/

int sizeDiff(String line) {
    var decoded = line.replace("\\\"", "\"")
            .replaceAll("\\\\x[0-9a-fA-F]{2}", "*")
            .replace("\\\\", "\\")
            .replaceAll("(^\")|(\"$)", "");
    return line.length() - decoded.length();
}

void main() {
    var res = Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .mapToInt(this::sizeDiff)
            .sum();
    IO.println(res);
}
