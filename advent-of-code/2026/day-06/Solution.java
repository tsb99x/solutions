/* FIXME : This code is messy and should be refactored!
time java -Xmx64m Solution.java < input.txt
538
41,52

________________________________________________________
Executed in  425.76 millis    fish           external
   usr time    1.55 secs    401.00 micros    1.55 secs
   sys time    0.09 secs    259.00 micros    0.09 secs
*/

record Vec2(
        int x,
        int y) {

    Vec2 plus(Vec2 other) {
        var newX = x + other.x;
        var newY = y + other.y;
        return new Vec2(newX, newY);
    }

    Vec2 minus(Vec2 other) {
        var newX = x - other.x;
        var newY = y - other.y;
        return new Vec2(newX, newY);
    }

    Vec2 rotateCCW() {
        return new Vec2(-y, x);
    }

    Vec2 max(Vec2 other) {
        var newX = Math.max(x, other.x);
        var newY = Math.max(y, other.y);
        return new Vec2(newX, newY);
    }

}

// FIXME : Well, this IS a rectangular grid, so len is not necessary a Vec2!
Vec2 coordsFor(int[][] grid, Vec2 len, int id) {
    for (var y = 0; y <= len.y; y++) {
        for (var x = 0; x <= len.x; x++) {
            if (grid[y][x] == id) {
                return new Vec2(x, y);
            }
        }
    }
    return null;
}

void main() {
    var graph = new HashMap<Integer, List<Integer>>();
    Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .forEach(line -> {
                var ioParts = line.split("-");
                var from = Integer.parseInt(ioParts[0]);
                var toParts = ioParts[1].split(",");
                var list = graph.computeIfAbsent(from, _ -> new ArrayList<Integer>());
                for (var toPart : toParts) {
                    var to = Integer.parseInt(toPart);
                    list.add(to);
                    graph.computeIfAbsent(to, _ -> new ArrayList<Integer>())
                            .add(from);
                }
            });
    // --- //
    // FIXME : Is 1000 actually necessary?
    // Dynamic array would be better?!
    // Is array necessary at all?
    // Just mark coords in graph!
    var grid = new int[1000][1000];
    var notPlaced = new HashSet<>(graph.keySet());
    var corners = graph.entrySet()
            .stream()
            .filter(x -> x.getValue().size() == 2)
            .map(Map.Entry::getKey)
            .toList();
    var borders = graph.entrySet()
            .stream()
            .filter(x -> x.getValue().size() == 3)
            .map(Map.Entry::getKey)
            .toList();
    // --- //
    var dir = new Vec2(1, 0);
    var pos = new Vec2(0, 0);
    var len = new Vec2(0, 0);
    var curr = corners.getFirst();
    do {
        grid[pos.y][pos.x] = curr;
        pos = pos.plus(dir);
        notPlaced.remove(curr);
        var border = graph.get(curr)
                .stream()
                .filter(borders::contains)
                .filter(notPlaced::contains)
                .findFirst();
        if (border.isPresent()) {
            curr = border.get();
        } else {
            curr = graph.get(curr)
                    .stream()
                    .filter(corners::contains)
                    .filter(notPlaced::contains)
                    .findFirst()
                    .orElse(null);
            dir = dir.rotateCCW();
            len = len.max(pos);
        }
    } while (curr != null);
    // --- //
    for (var y = 1; y < len.y; y++) {
        for (var x = 1; x < len.x; x++) {
            var top = grid[y - 1][x];
            var left = grid[y][x - 1];
            curr = graph.get(top)
                    .stream()
                    .filter(notPlaced::contains)
                    .filter(z -> graph.get(z).contains(left))
                    .findFirst()
                    .orElseThrow();
            grid[y][x] = curr;
            notPlaced.remove(curr);
        }
    }
    IO.println(grid[len.y / 2][len.x / 2]);
    // --- //
    var id1 = new Vec2(47, 30);
    var id2 = new Vec2(29, 59);
    var id3 = new Vec2(56, 35);
    var reference = List.of(
            id2.minus(id1),
            id3.minus(id1),
            id3.minus(id2));
    // --- //
    var my1 = coordsFor(grid, len, 1);
    var my2 = coordsFor(grid, len, 2);
    var my3 = coordsFor(grid, len, 3);
    var my2026 = coordsFor(grid, len, 2026);
    var vectors = List.of(
            my2.minus(my1),
            my3.minus(my1),
            my3.minus(my2));
    // --- //
    var fns = List.<UnaryOperator<Vec2>>of(
            v -> v,
            v -> new Vec2(v.x, -v.y),
            v -> new Vec2(-v.x, v.y),
            v -> new Vec2(-v.x, -v.y));
    var fn = fns.stream()
            .filter(f -> vectors.stream()
                    .map(f::apply)
                    .toList()
                    .equals(reference))
            .findFirst()
            .orElseThrow();
    var vectorTo2026 = my2026.minus(my1);
    var inTargetCoords = fn.apply(vectorTo2026);
    var coordsFor2026 = id1.plus(inTargetCoords);
    IO.println(coordsFor2026.x + "," + coordsFor2026.y);
}
