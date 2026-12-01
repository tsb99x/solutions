/*
time java -Xmx64m Part1.java < input.txt
111754

________________________________________________________
Executed in  326.99 millis    fish           external
   usr time    1.03 secs    547.00 micros    1.03 secs
   sys time    0.09 secs    186.00 micros    0.09 secs
*/

static final Pattern INTEGER = Pattern.compile("(-?\\d{1,3})");

void main() {
    var input = IO.readln();
    var sum = INTEGER.matcher(input)
            .results()
            .map(MatchResult::group)
            .mapToInt(Integer::parseInt)
            .sum();
    IO.println(sum);
}
