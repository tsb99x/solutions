/*
time java -Xmx64m Part1.java < input.txt
258

________________________________________________________
Executed in  376.61 millis    fish           external
   usr time    1.17 secs    641.00 micros    1.17 secs
   sys time    0.11 secs    121.00 micros    0.11 secs
*/

static final String VOWELS = "aeiou";
static final List<String> FORBIDDEN = List.of("ab", "cd", "pq", "xy");

boolean isNice(String s) {
    var hasAtLeast3Vowels = s.codePoints()
            .filter(ch -> VOWELS.indexOf(ch) >= 0)
            .count() >= 3;

    var hasDuplicateChars = s.codePoints()
            .boxed()
            .gather(Gatherers.windowSliding(2))
            .anyMatch(w -> w.getFirst().equals(w.getLast()));

    var hasNoForbidden = FORBIDDEN.stream()
            .noneMatch(s::contains);

    return hasAtLeast3Vowels
            && hasDuplicateChars
            && hasNoForbidden;
}

void main() {
    var counter = Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .filter(this::isNice)
            .count();
    IO.println(counter);
}
