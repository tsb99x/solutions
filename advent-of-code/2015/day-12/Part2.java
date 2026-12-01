/*
time java -Xmx64m Part2.java < input.txt
65402

________________________________________________________
Executed in  334.57 millis    fish           external
   usr time    1.10 secs    525.00 micros    1.10 secs
   sys time    0.09 secs    181.00 micros    0.09 secs
*/

static final Pattern OBJECT = Pattern.compile("\\{[^{]+?}");
static final Pattern INTEGER = Pattern.compile("(-?\\d{1,9})");

String sumInts(String s) {
    var sum = INTEGER.matcher(s)
            .results()
            .map(MatchResult::group)
            .mapToInt(Integer::parseInt)
            .sum();
    return Integer.toString(sum);
}

void main() {
    var input = IO.readln();
    for (var m = OBJECT.matcher(input); m.find(); m = OBJECT.matcher(input)) {
        input = m.replaceAll(r -> {
            var object = r.group();
            return object.contains(":\"red\"") ? "null" : sumInts(object);
        });
    }
    IO.println(sumInts(input));
}
