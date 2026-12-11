/* FIXME : This code is a quick proof-of-concept, REWRITE!
time java -Xmx64m Solution.java < input.txt
8019015902

________________________________________________________
Executed in  397.58 millis    fish           external
   usr time    1.39 secs    432.00 micros    1.39 secs
   sys time    0.09 secs    216.00 micros    0.09 secs
*/

long microsecondsToPrint(char[][] board) {
    var traceCost = Map.of(
            '.', 0,
            '#', 0,
            '|', 2,
            '-', 3,
            'F', 5,
            '7', 7,
            'L', 11,
            'J', 13);
    var totalCost = 0L;
    for (var row = 0; row < board.length; row++) {
        var line = board[row];
        for (var col = 0; col < line.length; col++) {
            var ch = line[col];
            var positionFactor = 1 + row + (1000 * col);
            totalCost += positionFactor * traceCost.get(ch);
        }
    }
    return totalCost;
}

char cellAt(char[][] board, int x, int y) {
    if (y >= 0 && y < board.length
            && x >= 0 && x < board[y].length) {
        return board[y][x];
    } else {
        return '#';
    }
}

int deduce(char[][] board) {
    var noRight = Set.of('#', '|', '7', 'J');
    var haveRight = Set.of('-', 'F', 'L');
    var noLeft = Set.of('#', '|', 'F', 'L');
    var haveLeft = Set.of('-', '7', 'J');
    var noBottom = Set.of('#', '-', 'L', 'J');
    var haveBottom = Set.of('|', 'F', '7');
    var noTop = Set.of('#', '-', 'F', '7');
    var haveTop = Set.of('|', 'L', 'J');

    int placed = 0;
    for (int y = 0; y < board.length; y++) {
        var row = board[y];
        for (int x = 0; x < row.length; x++) {
            if (row[x] != '.') {
                continue;
            }
            var onLeft = cellAt(board, x - 1, y);
            var onTop = cellAt(board, x, y - 1);
            var onRight = cellAt(board, x + 1, y);
            var onBottom = cellAt(board, x, y + 1);
            // FIXME : Simplify?! Some checks are excessive and can be removed...
            if (noRight.contains(onLeft) && noBottom.contains(onTop)) {
                row[x] = 'F';
                placed++;
                continue;
            }
            if (noLeft.contains(onRight) && noBottom.contains(onTop)) {
                row[x] = '7';
                placed++;
                continue;
            }
            if (noRight.contains(onLeft) && noTop.contains(onBottom)) {
                row[x] = 'L';
                placed++;
                continue;
            }
            if (noLeft.contains(onRight) && noTop.contains(onBottom)) {
                row[x] = 'J';
                placed++;
                continue;
            }
            if (noLeft.contains(onRight) && noRight.contains(onLeft)
                    && ((haveBottom.contains(onTop) || haveTop.contains(onBottom))
                            || (onTop == '.' && onBottom == '.'))) {
                row[x] = '|';
                placed++;
                continue;
            }
            if (noBottom.contains(onTop) && noTop.contains(onBottom)
                    && ((haveRight.contains(onLeft) || haveLeft.contains(onRight))
                            || (onLeft == '.' && onRight == '.'))) {
                row[x] = '-';
                placed++;
                continue;
            }
            if (haveRight.contains(onLeft) && haveLeft.contains(onRight)) {
                row[x] = '-';
                placed++;
                continue;
            }
            if (haveBottom.contains(onTop) && haveTop.contains(onBottom)) {
                row[x] = '|';
                placed++;
                continue;
            }
            if (haveLeft.contains(onRight) && haveTop.contains(onBottom)) {
                row[x] = 'F';
                placed++;
                continue;
            }
            if (haveLeft.contains(onRight) && haveBottom.contains(onTop)) {
                row[x] = 'L';
                placed++;
                continue;
            }
            if (haveRight.contains(onLeft) && haveTop.contains(onBottom)) {
                row[x] = '7';
                placed++;
                continue;
            }
            if (haveRight.contains(onLeft) && haveBottom.contains(onTop)) {
                row[x] = 'J';
                placed++;
                continue;
            }
        }
    }
    return placed;
}

void main() {
    var board = Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .map(String::toCharArray)
            .toArray(char[][]::new);

    var res = 0;
    do {
        res = deduce(board);
    } while (res > 0);

    // FIXME : Debug stuff!
    // for (int i = 0; i < board.length; i++) {
    // var row = board[i];
    // for (int j = 0; j < row.length; j++) {
    // IO.print(row[j]);
    // }
    // IO.println();
    // }

    var printTime = microsecondsToPrint(board);
    IO.println(printTime);
}
