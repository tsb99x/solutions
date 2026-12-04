/*
time java -Xmx64m Solution.java < input.txt
1578
10132

________________________________________________________
Executed in  361.44 millis    fish           external
   usr time    1.15 secs    740.00 micros    1.15 secs
   sys time    0.08 secs      0.00 micros    0.08 secs
*/

// FIXME : Works only for square grids!
class Grid {

    int[][] curr;
    int[][] next;

    Grid(List<String> lines) {
        curr = new int[lines.size() + 2][lines.size() + 2];
        next = new int[lines.size() + 2][lines.size() + 2];
        for (var y = 0; y < lines.size(); y++) {
            var line = lines.get(y);
            for (var x = 0; x < line.length(); x++) {
                curr[y + 1][x + 1] = switch (line.codePointAt(x)) {
                    case '@' -> 1;
                    case '.' -> 0;
                    default -> 0;
                };
            }
        }
    }

    int removeRolls() {
        for (var row : next) {
            Arrays.fill(row, 0);
        }
        var rollsRemoved = 0;
        for (var y = 1; y < curr.length - 1; y++) {
            for (var x = 1; x < curr.length - 1; x++) {
                if (curr[y][x] != 1) {
                    continue;
                }
                var neighbors = curr[y - 1][x - 1]
                        + curr[y - 1][x]
                        + curr[y - 1][x + 1]
                        + curr[y][x - 1]
                        + curr[y][x + 1]
                        + curr[y + 1][x - 1]
                        + curr[y + 1][x]
                        + curr[y + 1][x + 1];
                if (neighbors < 4) {
                    next[y][x] = 0;
                    rollsRemoved++;
                } else {
                    next[y][x] = 1;
                }
            }
        }
        var tmp = curr;
        curr = next;
        next = tmp;
        return rollsRemoved;
    }

}

void main() {
    var lines = Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .toList();
    var grid1 = new Grid(lines);
    IO.println(grid1.removeRolls());
    var grid2 = new Grid(lines);
    var rollsRemoved = IntStream.generate(grid2::removeRolls)
            .takeWhile(x -> x > 0)
            .sum();
    IO.println(rollsRemoved);
}
