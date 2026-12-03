/*
time java -Xmx64m Part2.java
6989950

________________________________________________________
Executed in  431.98 millis    fish           external
   usr time    1.16 secs    672.00 micros    1.16 secs
   sys time    0.08 secs      0.00 micros    0.08 secs
*/

void appendCounterAndCharacter(StringBuilder sb, int counter, int codepoint) {
    var character = Character.toString(codepoint);
    sb.append(counter).append(character);
}

String lookAndSay(String source) {
    var result = new StringBuilder();
    var codepoints = source.codePoints().toArray();
    var prev = codepoints[0];
    var counter = 1;
    for (var i = 1; i < codepoints.length; i++) {
        var next = codepoints[i];
        if (next != prev) {
            appendCounterAndCharacter(result, counter, prev);
            prev = next;
            counter = 1;
        } else {
            counter++;
        }
    }
    appendCounterAndCharacter(result, counter, prev);
    return result.toString();
}

void main() {
    var str = "1321131112";
    for (int i = 0; i < 50; i++) {
        str = lookAndSay(str);
    }
    IO.println(str.length());
}
