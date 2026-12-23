/*
time java -Xmx64m Solution.java < input.txt
291
159

________________________________________________________
Executed in  349.06 millis    fish           external
   usr time    1.13 secs    349.00 micros    1.13 secs
   sys time    0.05 secs    249.00 micros    0.05 secs
*/

record Vec2(
        int x,
        int y) {

    Vec2 plus(Vec2 other) {
        return new Vec2(x + other.x, y + other.y);
    }

    Vec2 rotateCW() {
        return new Vec2(y, -x);
    }

    Vec2 rotateCCW() {
        return new Vec2(-y, x);
    }

    int manhattanDistanceToOrigin() {
        return Math.abs(x) + Math.abs(y);
    }

}

void main() {
    var regex = Pattern.compile("([LR])(\\d{1,9})");
    var input = IO.readln();
    var position = new Vec2(0, 0);
    var direction = new Vec2(0, 1);
    var matcher = regex.matcher(input);
    var visited = new HashSet<>(Set.of(position));
    Vec2 visitedTwice = null;
    while (matcher.find()) {
        direction = switch (matcher.group(1)) {
            case "L" -> direction.rotateCCW();
            case "R" -> direction.rotateCW();
            default -> throw new IllegalArgumentException();
        };
        var steps = Integer.parseInt(matcher.group(2));
        for (var i = 0; i < steps; i++) {
            position = position.plus(direction);
            if (!visited.add(position) && visitedTwice == null) {
                visitedTwice = position;
            }
        }
    }
    IO.println(position.manhattanDistanceToOrigin());
    IO.println(visitedTwice.manhattanDistanceToOrigin());
}
