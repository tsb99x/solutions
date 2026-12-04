/*
time java -Xmx64m Solution.java < input.txt
701
352340558684863

________________________________________________________
Executed in  385.63 millis    fish           external
   usr time    1.32 secs    433.00 micros    1.32 secs
   sys time    0.08 secs    231.00 micros    0.08 secs
*/

record Range(
        long from,
        long to) {

    Range(String s) {
        var parts = s.split("-");
        var from = Long.parseLong(parts[0]);
        var to = Long.parseLong(parts[1]);
        this(from, to);
    }

    boolean contains(long id) {
        return from <= id && id <= to;
    }

    boolean intersects(Range other) {
        return other.from <= to && from <= other.to;
    }

    Range union(Range other) {
        var newFrom = Math.min(from, other.from);
        var newTo = Math.max(to, other.to);
        return new Range(newFrom, newTo);
    }

    long idsCount() {
        return to - from + 1;
    }

}

List<Range> mergeRanges(List<Range> ranges) {
    var result = new ArrayList<Range>();
    var sortedList = ranges.stream()
            .sorted((a, b) -> Long.compare(a.from, b.from))
            .toList();
    var last = sortedList.get(0);
    for (var i = 1; i < sortedList.size(); i++) {
        var curr = sortedList.get(i);
        if (curr.intersects(last)) {
            last = curr.union(last);
        } else {
            result.add(last);
            last = curr;
        }
    }
    result.add(last);
    return result;
}

void main() {
    var freshIdRanges = Stream.generate(IO::readln)
            .takeWhile(s -> !s.isEmpty())
            .map(Range::new)
            .toList();
    var freshIdsCount = Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .mapToLong(Long::parseLong)
            .filter(id -> freshIdRanges.stream()
                    .anyMatch(range -> range.contains(id)))
            .count();
    IO.println(freshIdsCount);
    var totalFreshIds = mergeRanges(freshIdRanges)
            .stream()
            .mapToLong(Range::idsCount)
            .sum();
    IO.println(totalFreshIds);
}
