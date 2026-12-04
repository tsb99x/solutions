/*
time java -Xmx64m Solution.java < input.txt
1100
6358

________________________________________________________
Executed in  355.34 millis    fish           external
   usr time    1.20 secs    374.00 micros    1.20 secs
   sys time    0.06 secs    192.00 micros    0.06 secs
*/

record Rotation(
        int direction,
        int steps) {

    Rotation(String line) {
        var move = (line.charAt(0) == 'L') ? -1 : 1;
        var steps = Integer.parseInt(line, 1, line.length(), 10);
        this(move, steps);
    }

}

void main() {
    var moves = Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .map(Rotation::new)
            .toList();
    var position = 50;
    var clicksAfterMoves = 0;
    var clicksWithinMoves = 0;
    for (var move : moves) {
        for (var i = 0; i < move.steps; i++) {
            position += move.direction;
            position %= 100;
            if (position == 0) {
                clicksWithinMoves++;
            }
        }
        if (position == 0) {
            clicksAfterMoves++;
        }
    }
    IO.println(clicksAfterMoves);
    IO.println(clicksWithinMoves);
}
