/*
time java -Xmx64m Solution.java < input.txt
258
53

________________________________________________________
Executed in  409.43 millis    fish           external
   usr time    1.33 secs    567.00 micros    1.33 secs
   sys time    0.10 secs      0.00 micros    0.10 secs
*/

static final String VOWELS = "aeiou";
static final List<String> FORBIDDEN = List.of("ab", "cd", "pq", "xy");

boolean isNicePartOne(String s) {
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

boolean isNicePartTwo(String s) {
    var span = 2;
    var hasRepeatingSubsequence = s.codePoints()
            .boxed()
            .gather(Gatherers.windowSliding(span))
            .map(w -> w.stream()
                    .map(Character::toString)
                    .collect(Collectors.joining()))
            .map(ws -> s.lastIndexOf(ws) - s.indexOf(ws))
            .anyMatch(d -> d >= span);

    var hasRepeatingLetter = s.codePoints()
            .boxed()
            .gather(Gatherers.windowSliding(3))
            .anyMatch(w -> w.getFirst().equals(w.getLast()));

    return hasRepeatingSubsequence
            && hasRepeatingLetter;
}

void main() {
    var lines = Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .toList();
    var partOne = lines.stream()
            .filter(this::isNicePartOne)
            .count();
    IO.println(partOne);
    var partTwo = lines.stream()
            .filter(this::isNicePartTwo)
            .count();
    IO.println(partTwo);
}
