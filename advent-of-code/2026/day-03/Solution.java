/*
time java -Xmx64m Solution.java < input.txt
390
2408

________________________________________________________
Executed in  379.93 millis    fish           external
   usr time    1.19 secs    506.00 micros    1.19 secs
   sys time    0.06 secs    156.00 micros    0.06 secs
*/

boolean isTreeAt(List<String> lines, int y, int x) {
    if (y >= 0 && y < lines.size()) {
        var line = lines.get(y);
        if (x >= 0 && x < line.length()) {
            return line.charAt(x) == '#';
        }
    }
    return false;
}

int squaresForTree(List<String> lines, int y1, int x1, int maxLine) {
    var res = 0;
    var line = lines.get(y1);
    for (var x2 = x1 + 1; x2 < line.length(); x2++) {
        for (var y2 = y1; y2 < maxLine; y2++) {
            var xSide = x2 - x1;
            var ySide = y2 - y1;
            var y3 = y2 + xSide;
            var x3 = x2 - ySide;
            var y4 = y1 + xSide;
            var x4 = x1 - ySide;
            if (isTreeAt(lines, y2, x2)
                    && isTreeAt(lines, y3, x3)
                    && isTreeAt(lines, y4, x4)) {
                res++;
            }
        }
    }
    return res;
}

void main() {
    var lines = Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .toList();
    var alignedRects = 0;
    var allRects = 0;
    for (var y = 0; y < lines.size(); y++) {
        var line = lines.get(y);
        for (var x = 0; x < line.length(); x++) {
            if (line.charAt(x) == '#') {
                alignedRects += squaresForTree(lines, y, x, y + 1);
                allRects += squaresForTree(lines, y, x, lines.size());
            }
        }
    }
    IO.println(alignedRects);
    IO.println(allRects);
}
