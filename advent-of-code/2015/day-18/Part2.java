/*
time java -Xmx64m Part2.java < input.txt
1006

________________________________________________________
Executed in  362.46 millis    fish           external
   usr time    1.12 secs    572.00 micros    1.12 secs
   sys time    0.12 secs    186.00 micros    0.12 secs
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
                    case '#' -> 1;
                    case '.' -> 0;
                    default -> 0;
                };
            }
        }
    }

    void iterate() {
        for (var row : next) {
            Arrays.fill(row, 0);
        }
        for (var y = 1; y < 101; y++) {
            for (var x = 1; x < 101; x++) {
                var neighbors = curr[y - 1][x - 1]
                        + curr[y - 1][x]
                        + curr[y - 1][x + 1]
                        + curr[y][x - 1]
                        + curr[y][x + 1]
                        + curr[y + 1][x - 1]
                        + curr[y + 1][x]
                        + curr[y + 1][x + 1];
                if ((curr[y][x] == 1 && neighbors == 2)
                        || neighbors == 3) {
                    next[y][x] = 1;
                }
            }
        }
        next[1][1] = 1;
        next[1][100] = 1;
        next[100][1] = 1;
        next[100][100] = 1;
        var swap = curr;
        curr = next;
        next = swap;
    }

    int lightsOn() {
        var counter = 0;
        for (var y = 1; y < curr.length - 1; y++) {
            for (var x = 1; x < curr.length - 1; x++) {
                counter += curr[y][x];
            }
        }
        return counter;
    }

}

void main() {
    var input = Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .toList();
    var grid = new Grid(input);
    for (var i = 0; i < 100; i++) {
        grid.iterate();
    }
    IO.println(grid.lightsOn());
}
