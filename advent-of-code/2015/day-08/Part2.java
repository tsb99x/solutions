/*
time java -Xmx64m Part2.java < input.txt
2117

________________________________________________________
Executed in  344.59 millis    fish           external
   usr time    1.06 secs    556.00 micros    1.06 secs
   sys time    0.05 secs    216.00 micros    0.05 secs
*/

int sizeDiff(String line) {
    var encoded = line.replace("\\", "\\\\")
            .replace("\"", "\\\"");
    encoded = "\"" + encoded + "\"";
    return encoded.length() - line.length();
}

void main() {
    var res = Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .mapToInt(this::sizeDiff)
            .sum();
    IO.println(res);
}
