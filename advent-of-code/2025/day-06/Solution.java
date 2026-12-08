/* FIXME : Wow, this code is messy! REFACTOR!
time java -Xmx64m Solution.java < input.txt
5381996914800
9627174150897

________________________________________________________
Executed in  370.62 millis    fish           external
   usr time    1.29 secs    428.00 micros    1.29 secs
   sys time    0.07 secs    155.00 micros    0.07 secs
*/

long applyOp(String op, List<Long> args) {
    return switch (op) {
        case "+" -> args.stream().reduce(0L, (a, b) -> a + b);
        case "*" -> args.stream().reduce(1L, (a, b) -> a * b);
        default -> 0;
    };
}

long applyOpsNormal(List<String> lines) {
    var splitted = lines.stream()
            .map(s -> s.trim().split("\\s+"))
            .toList();
    var sum = 0L;
    var ops = splitted.getLast();
    for (var op = 0; op < ops.length; op++) {
        var list = new ArrayList<Long>();
        for (var row = 0; row < lines.size() - 1; row++) {
            var cell = splitted.get(row)[op];
            list.add(Long.parseLong(cell));
        }
        sum += applyOp(ops[op], list);
    }
    return sum;
}

long applyOpsVertical(List<String> lines) {
    var sum = 0L;
    var ops = lines.getLast()
            .trim()
            .split("\\s+");
    var op = 0;
    var list = new ArrayList<Long>();
    for (var col = 0; col < lines.getFirst().length(); col++) {
        var digits = new char[lines.size() - 1];
        for (var row = 0; row < digits.length; row++) {
            digits[row] = lines.get(row).charAt(col);
        }
        var str = String.valueOf(digits);
        if (str.isBlank()) {
            sum += applyOp(ops[op], list);
            list.clear();
            op++;
        } else {
            list.add(Long.parseLong(str.trim()));
        }
    }
    sum += applyOp(ops[op], list);
    return sum;
}

void main() {
    var lines = Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .toList();
    IO.println(applyOpsNormal(lines));
    IO.println(applyOpsVertical(lines));
}
