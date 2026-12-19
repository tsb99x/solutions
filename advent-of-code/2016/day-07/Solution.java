/*
time java -Xmx64m Solution.java < input.txt
115
231

________________________________________________________
Executed in  418.76 millis    fish           external
   usr time    1.54 secs      0.00 micros    1.54 secs
   sys time    0.12 secs    800.00 micros    0.12 secs
*/

Stream<String> subWindowSliding(String source, int sublen) {
    return IntStream.rangeClosed(0, source.length() - sublen)
            .mapToObj(i -> source.substring(i, i + sublen));
}

boolean containsABBA(String source) {
    return subWindowSliding(source, 4)
            .anyMatch(s -> s.charAt(0) == s.charAt(3)
                    && s.charAt(1) == s.charAt(2)
                    && s.charAt(0) != s.charAt(1));
}

Stream<String> nth(String[] sources, int from, int step) {
    return IntStream.iterate(from, i -> i < sources.length, i -> i + step)
            .mapToObj(i -> sources[i]);
}

Stream<String> findABA(String source) {
    return subWindowSliding(source, 3)
            .filter(s -> s.charAt(0) == s.charAt(2)
                    && s.charAt(0) != s.charAt(1));
}

String complementABA(String aba) {
    return new String(new char[] { aba.charAt(1), aba.charAt(0), aba.charAt(1) });
}

record Counts(int tls, int ssl) {

    Counts sum(Counts other) {
        return new Counts(tls + other.tls, ssl + other.ssl);
    }

}

void main() {
    var result = Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .map(line -> {
                var parts = line.split("[\\[\\]]");
                var abbaOutsideOfBrackets = nth(parts, 0, 2)
                        .anyMatch(this::containsABBA);
                var abbaInsideBrackets = nth(parts, 1, 2)
                        .anyMatch(this::containsABBA);
                var expectedBABs = nth(parts, 0, 2)
                        .flatMap(this::findABA)
                        .map(this::complementABA)
                        .toList();
                var hasExpectedBABs = nth(parts, 1, 2)
                        .flatMap(this::findABA)
                        .anyMatch(expectedBABs::contains);
                return new Counts(
                        (abbaOutsideOfBrackets && !abbaInsideBrackets) ? 1 : 0,
                        (hasExpectedBABs) ? 1 : 0);
            })
            .reduce(Counts::sum)
            .orElseThrow();
    IO.println(result.tls);
    IO.println(result.ssl);
}
