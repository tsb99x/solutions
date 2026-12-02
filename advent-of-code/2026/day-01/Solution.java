/*
time java -Xmx64m Solution.java < input.txt
65837772
49776384

________________________________________________________
Executed in  368.88 millis    fish           external
   usr time    1.20 secs    398.00 micros    1.20 secs
   sys time    0.10 secs    133.00 micros    0.10 secs
*/

long multiplyTop3(Map<Long, Long> groups, Comparator<Long> comparator) {
    return groups.entrySet().stream()
            .sorted(Comparator.comparing(Map.Entry::getValue, comparator))
            .limit(3)
            .mapToLong(Map.Entry::getKey)
            .reduce(1, (a, b) -> a * b);
}

void main() {
    var groups = Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .map(Long::parseLong)
            .collect(Collectors.groupingBy(x -> x, Collectors.counting()));
    IO.println(multiplyTop3(groups, Comparator.reverseOrder()));
    IO.println(multiplyTop3(groups, Comparator.naturalOrder()));
}
