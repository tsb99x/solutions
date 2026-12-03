/*
time java -Xmx64m Part1.java
492982

________________________________________________________
Executed in  341.58 millis    fish           external
   usr time    1.05 secs      0.00 micros    1.05 secs
   sys time    0.06 secs    585.00 micros    0.06 secs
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
    for (int i = 0; i < 40; i++) {
        str = lookAndSay(str);
    }
    IO.println(str.length());
}
