/*
time java -Xmx64m Solution2.java < input.txt
17893
45651060

________________________________________________________
Executed in  420.23 millis    fish           external
   usr time    1.48 secs    365.00 micros    1.48 secs
   sys time    0.10 secs    199.00 micros    0.10 secs
*/

final Pattern DIGIT = Pattern.compile("^\\[(\\d)\\]$");
final Pattern MULTIPLY = Pattern.compile("^\\[\\*(\\d)\\]$");
final Pattern DIVIDE = Pattern.compile("^\\[/(\\d)\\]$");
final Pattern REPLACE = Pattern.compile("^\\[(\\d)->(\\d)\\]$");

int applyOp(int num, String op) {
    if (op.isBlank()) {
        return num;
    }
    var m = DIGIT.matcher(op);
    if (m.find()) {
        var digit = Integer.parseInt(m.group(1));
        return num * 10 + digit;
    }
    m = MULTIPLY.matcher(op);
    if (m.find()) {
        var mul = Integer.parseInt(m.group(1));
        return num * mul;
    }
    m = DIVIDE.matcher(op);
    if (m.find()) {
        var div = Integer.parseInt(m.group(1));
        return num / div;
    }
    m = REPLACE.matcher(op);
    if (m.find()) {
        var old = m.group(1);
        var upd = m.group(2);
        var digits = Integer.toString(num)
                .codePoints()
                .mapToObj(Character::toString)
                .map(s -> (s.equals(old)) ? upd : s)
                .collect(Collectors.joining());
        return Integer.parseInt(digits);
    }
    if (op.equals("[oct]")) {
        var digits = Integer.toString(num, 8);
        return Integer.parseInt(digits);
    }
    if (op.equals("[bksp]")) {
        return num / 10;
    }
    throw new IllegalArgumentException("Failed to parse op '" + op + "'!");
}

int pressNButtonsAndGetSum(String[] ops) {
    var visited = new HashSet<Integer>();
    var queue = new ArrayDeque<Integer>();
    queue.push(0);
    while (!queue.isEmpty()) {
        var el = queue.pop();
        for (var op : ops) {
            var num = applyOp(el, op);
            if (num < 10000 && !visited.contains(num)) {
                visited.add(num);
                queue.push(num);
            }
        }
    }
    return visited.stream()
            .mapToInt(x -> x)
            .sum();
}

// FIXME : This can be merged into NButtons variant!
int press3ButtonsAndGetSum(String[] ops) {
    var eops = new ArrayList<String>();
    Collections.addAll(eops, ops);
    var visited = new HashSet<Integer>();
    eops.add("");
    for (var i : eops) {
        for (var j : eops) {
            for (var k : eops) {
                var r1 = applyOp(0, i);
                var r2 = applyOp(r1, j);
                var r3 = applyOp(r2, k);
                visited.add(r3);
            }
        }
    }
    return visited.stream()
            .mapToInt(x -> x)
            .sum();
}

void main() {
    var ops = IO.readln().split(" ");
    IO.println(press3ButtonsAndGetSum(ops));
    IO.println(pressNButtonsAndGetSum(ops));
}
