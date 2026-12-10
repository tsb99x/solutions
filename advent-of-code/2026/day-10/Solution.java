/*
time java -Xmx64m Solution.java < input.txt
30468096000

________________________________________________________
Executed in  397.07 millis    fish           external
   usr time    1.31 secs    797.00 micros    1.31 secs
   sys time    0.08 secs      0.00 micros    0.08 secs
*/

record Vec2(
        int x,
        int y) {

    Vec2 plus(Vec2 other) {
        return new Vec2(x + other.x, y + other.y);
    }

}

int codePointAt(List<String> lines, Vec2 pos) {
    return lines.get(pos.y)
            .codePointAt(pos.x);
}

record Step(
        int iteration,
        Set<Vec2> visited,
        Vec2 position) {

    Step(Vec2 position) {
        this(0, Set.of(position), position);
    }

    Step goNext(Vec2 nextPosition) {
        var nextVisited = new HashSet<>(visited);
        nextVisited.add(nextPosition);
        return new Step(iteration + 1, nextVisited, nextPosition);
    }
}

static final List<Vec2> DIRECTIONS = List.of(
        new Vec2(0, -1),
        new Vec2(1, 0),
        new Vec2(0, 1),
        new Vec2(-1, 0));

void tryNext(Deque<Step> queue, List<String> lines, Step step, Vec2 direction) {
    var nextPosition = step.position.plus(direction);
    if (!step.visited.contains(nextPosition)
            && codePointAt(lines, nextPosition) != '#') {
        queue.push(step.goNext(nextPosition));
    }
}

int pathLength(List<String> lines, Vec2 start) {
    var queue = new ArrayDeque<Step>();
    queue.push(new Step(start));
    while (!queue.isEmpty()) {
        var step = queue.poll();
        if (codePointAt(lines, step.position) == 'S') {
            return step.iteration;
        }
        DIRECTIONS.forEach(v -> tryNext(queue, lines, step, v));
    }
    throw new IllegalStateException("Failed to find path!");
}

List<List<String>> splitByEmptyLine(List<String> source) {
    var splits = IntStream.range(-1, source.size() + 1)
            .filter(x -> x == -1 || x == source.size() || source.get(x).isEmpty())
            .toArray();
    return IntStream.range(0, splits.length - 1)
            .mapToObj(x -> source.subList(splits[x] + 1, splits[x + 1]))
            .toList();
}

int sumOfPaths(List<String> lines) {
    var startLine = lines.get(1);
    var robots = IntStream.range(0, startLine.length())
            .filter(x -> startLine.codePointAt(x) == '@')
            .mapToObj(x -> new Vec2(x, 1))
            .toList();
    return robots.stream()
            .mapToInt(r -> pathLength(lines, r))
            .sum();
}

void main() {
    var lines = Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .toList();
    var product = splitByEmptyLine(lines).stream()
            .mapToLong(this::sumOfPaths)
            .reduce(1, (a, b) -> a * b);
    IO.println(product);
}
