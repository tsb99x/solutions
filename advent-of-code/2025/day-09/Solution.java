/*
time java -Xmx64m Solution.java < input.txt
4741848414

________________________________________________________
Executed in  388.86 millis    fish           external
   usr time    1.36 secs      0.00 micros    1.36 secs
   sys time    0.12 secs    613.00 micros    0.12 secs
*/

record Point(
        int x,
        int y) {

    Point(String line) {
        var parts = line.split(",");
        this(
                Integer.parseInt(parts[0]),
                Integer.parseInt(parts[1]));
    }
}

record Rect(
        long area) {

    Rect(Point a, Point b) {
        var sideX = Math.abs(a.x - b.x) + 1;
        var sideY = Math.abs(a.y - b.y) + 1;
        var area = (long) sideX * sideY;
        this(area);
    }
}

void main() {
    var points = Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .map(Point::new)
            .toList();
    var rects = new ArrayList<Rect>();
    for (var i = 0; i < points.size(); i++) {
        for (var j = i + 1; j < points.size(); j++) {
            var a = points.get(i);
            var b = points.get(j);
            rects.add(new Rect(a, b));
        }
    }
    rects.sort(Comparator.comparing(Rect::area, Comparator.reverseOrder()));
    var maxRedRect = rects.getFirst();
    IO.println(maxRedRect.area);
}
