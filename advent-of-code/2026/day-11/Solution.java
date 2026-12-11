/*
time java -Xmx64m Solution.java < input.txt
25520871

________________________________________________________
Executed in  351.16 millis    fish           external
   usr time    1.10 secs    202.00 micros    1.10 secs
   sys time    0.10 secs    347.00 micros    0.10 secs
*/

void main() {
    var instructions = Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .toList();
    // FIXME : if part can be extracted into singular dispatcher!
    var add = Pattern.compile("^acc = acc \\+ (-?\\d{1,18})$");
    var addIf = Pattern.compile("^acc = acc \\+ (-?\\d{1,18}) if acc ([><]) (-?\\d{1,18})$");
    var sub = Pattern.compile("^acc = (-?\\d{1,18}) - acc$");
    var subIf = Pattern.compile("^acc = (-?\\d{1,18}) - acc if acc ([><]) (-?\\d{1,18})$");
    var acc = 2026L;
    for (var instruction : instructions) {
        var m = add.matcher(instruction);
        if (m.find()) {
            var num = Long.parseLong(m.group(1));
            acc += num;
            continue;
        }
        m = addIf.matcher(instruction);
        if (m.find()) {
            var num = Long.parseLong(m.group(1));
            var op = m.group(2);
            var ref = Long.parseLong(m.group(3));
            acc = switch (op) {
                case ">" -> acc > ref ? acc + num : acc;
                case "<" -> acc < ref ? acc + num : acc;
                default -> throw new IllegalStateException();
            };
            continue;
        }
        m = sub.matcher(instruction);
        if (m.find()) {
            var num = Long.parseLong(m.group(1));
            acc = num - acc;
            continue;
        }
        m = subIf.matcher(instruction);
        if (m.find()) {
            var num = Long.parseLong(m.group(1));
            var op = m.group(2);
            var ref = Long.parseLong(m.group(3));
            acc = switch (op) {
                case ">" -> acc > ref ? num - acc : acc;
                case "<" -> acc < ref ? num - acc : acc;
                default -> throw new IllegalStateException();
            };
            continue;
        }
        throw new IllegalArgumentException(
                "Failed to parse instruction '" + instruction + "'!");
    }
    IO.println(acc);
}
