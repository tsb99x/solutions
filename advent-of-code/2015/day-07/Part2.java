/*
time java -Xmx64m Part2.java < input.txt
2797

________________________________________________________
Executed in  383.79 millis    fish           external
   usr time    1.25 secs    543.00 micros    1.25 secs
   sys time    0.10 secs    239.00 micros    0.10 secs
*/

class Circuit {

    private static final Pattern input = Pattern.compile("^(\\w+) -> (\\w+)$");
    private static final Pattern not = Pattern.compile("^NOT (\\w+) -> (\\w+)$");
    private static final Pattern binary = Pattern.compile("^(\\w+) (\\w+) (\\w+) -> (\\w+)$");

    private final Map<String, IntSupplier> wires = new HashMap<>();
    private final Map<String, Integer> memo = new HashMap<>();

    void resetMemo() {
        memo.clear();
    }

    int resolve(String dep) {
        if (dep.codePoints().allMatch(Character::isDigit)) {
            return Integer.parseInt(dep);
        }
        if (memo.containsKey(dep)) {
            return memo.get(dep);
        }
        var value = wires.get(dep).getAsInt();
        memo.put(dep, value);
        return value;
    }

    void parse(String line) {
        var matcher = input.matcher(line);
        if (matcher.find()) {
            var a = matcher.group(1);
            var wire = matcher.group(2);
            wires.put(wire, () -> resolve(a));
            return;
        }
        matcher = not.matcher(line);
        if (matcher.find()) {
            var a = matcher.group(1);
            var wire = matcher.group(2);
            wires.put(wire, () -> ~resolve(a));
            return;
        }
        matcher = binary.matcher(line);
        if (matcher.find()) {
            var a = matcher.group(1);
            var op = matcher.group(2);
            var b = matcher.group(3);
            var wire = matcher.group(4);
            wires.put(wire, switch (op) {
                case "AND" -> () -> resolve(a) & resolve(b);
                case "LSHIFT" -> () -> resolve(a) << resolve(b);
                case "OR" -> () -> resolve(a) | resolve(b);
                case "RSHIFT" -> () -> resolve(a) >> resolve(b);
                default -> throw new IllegalArgumentException("Failed to parse op '" + op + "'!");
            });
            return;
        }
        throw new IllegalArgumentException("Failed to parse line '" + line + "'!");
    }

}

void main() {
    var circuit = new Circuit();
    Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .forEach(circuit::parse);
    var aVal = circuit.resolve("a");
    circuit.parse(aVal + " -> b");
    circuit.resetMemo();
    IO.println(circuit.resolve("a"));
}
