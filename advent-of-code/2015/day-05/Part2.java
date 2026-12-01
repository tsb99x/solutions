/*
time java -Xmx64m Part2.java < input.txt
53

________________________________________________________
Executed in  364.36 millis    fish           external
   usr time    1.25 secs    510.00 micros    1.25 secs
   sys time    0.07 secs    239.00 micros    0.07 secs
*/

boolean isNice(String s) {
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

    return hasRepeatingSubsequence && hasRepeatingLetter;
}

void main() {
    var counter = Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .filter(this::isNice)
            .count();
    IO.println(counter);
}
