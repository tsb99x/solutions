/*
time java -Xmx64m Solution.java < input.txt
400410
15343601

________________________________________________________
Executed in  599.51 millis    fish           external
   usr time    1.40 secs    415.00 micros    1.40 secs
   sys time    0.06 secs    208.00 micros    0.06 secs
*/

class Lights {

    static final Pattern PATTERN = Pattern.compile(
            "^(turn on|toggle|turn off) (\\d+),(\\d+) through (\\d+),(\\d+)$");

    final BiFunction<String, Integer, Integer> opFunction;
    final int[][] grid = new int[1000][1000];

    Lights(BiFunction<String, Integer, Integer> opFunction) {
        this.opFunction = opFunction;
    }

    void apply(String cmd) {
        var matcher = PATTERN.matcher(cmd);
        if (!matcher.find()) {
            throw new IllegalArgumentException("Failed to parse command '%s'!".formatted(cmd));
        }
        var op = matcher.group(1);
        var fromX = Integer.parseInt(matcher.group(2));
        var fromY = Integer.parseInt(matcher.group(3));
        var toX = Integer.parseInt(matcher.group(4));
        var toY = Integer.parseInt(matcher.group(5));
        for (var x = fromX; x <= toX; x++) {
            for (var y = fromY; y <= toY; y++) {
                grid[x][y] = opFunction.apply(op, grid[x][y]);
            }
        }
    }

    int totalBrightness() {
        int counter = 0;
        for (var x = 0; x < 1000; x++) {
            for (var y = 0; y < 1000; y++) {
                counter += grid[x][y];
            }
        }
        return counter;
    }

}

void main() {
    // FIXME : This is not the best merge of Part1 and Part2 files, refactor later!
    var lightsPartOne = new Lights((op, brightness) -> switch (op) {
        case "turn on" -> 1;
        case "toggle" -> 1 - brightness;
        case "turn off" -> 0;
        default -> throw new IllegalArgumentException("Failed to apply operation '%s'!"
                .formatted(op));
    });
    var lightsPartTwo = new Lights((op, brightness) -> switch (op) {
        case "turn on" -> brightness + 1;
        case "toggle" -> brightness + 2;
        case "turn off" -> Math.max(brightness - 1, 0);
        default -> throw new IllegalArgumentException("Failed to apply operation '%s'!"
                .formatted(op));
    });
    Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .forEach(s -> {
                lightsPartOne.apply(s);
                lightsPartTwo.apply(s);
            });
    IO.println(lightsPartOne.totalBrightness());
    IO.println(lightsPartTwo.totalBrightness());
}
