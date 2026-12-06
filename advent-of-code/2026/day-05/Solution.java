/*
time java -Xmx64m Solution.java < input.txt
17893
45651060

________________________________________________________
Executed in  428.50 millis    fish           external
   usr time    1.55 secs    632.00 micros    1.55 secs
   sys time    0.10 secs      0.00 micros    0.10 secs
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

record Result(
        int sumByDepth,
        int sumByValue) {
}

record Step(
        int num,
        int depth) {
}

Result pressButtonsAndGetSums(String[] ops, int maxDepth, int maxValue) {
    var byDepth = new HashSet<Integer>();
    var byValue = new HashSet<Integer>();
    var queue = new ArrayDeque<Step>();
    queue.push(new Step(0, 0));
    while (!queue.isEmpty()) {
        var curr = queue.pop();
        if (curr.depth <= maxDepth) {
            byDepth.add(curr.num);
        } else {
            if (byValue.contains(curr.num)) {
                continue;
            }
        }
        byValue.add(curr.num);
        for (var op : ops) {
            var next = applyOp(curr.num, op);
            if (next < maxValue) {
                queue.push(new Step(next, curr.depth + 1));
            }
        }
    }
    var sumByValue = byValue.stream().mapToInt(x -> x).sum();
    var sumByDepth = byDepth.stream().mapToInt(x -> x).sum();
    return new Result(sumByDepth, sumByValue);
}

void main() {
    var ops = IO.readln().split(" ");
    var res = pressButtonsAndGetSums(ops, 3, 10000);
    IO.println(res.sumByDepth);
    IO.println(res.sumByValue);
}
