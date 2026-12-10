/*
time java -Xmx64m Solution.java < input.txt
291
159

________________________________________________________
Executed in  334.42 millis    fish           external
   usr time    1.11 secs    510.00 micros    1.11 secs
   sys time    0.08 secs    212.00 micros    0.08 secs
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

    int manhattanDistanceTo(Vec2 other) {
        return Math.abs(x - other.x) + Math.abs(y - other.y);
    }
}

void main() {
    var regex = Pattern.compile("([LR])(\\d{1,9})");
    var input = IO.readln();
    var position = new Vec2(0, 0);
    var direction = new Vec2(0, 1);
    var matcher = regex.matcher(input);
    var visited = new HashSet<Vec2>();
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
            if (visited.contains(position) && visitedTwice == null) {
                visitedTwice = position;
            }
            visited.add(position);
        }
    }
    IO.println(new Vec2(0, 0).manhattanDistanceTo(position));
    IO.println(new Vec2(0, 0).manhattanDistanceTo(visitedTwice));
}
