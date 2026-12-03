/*
time java -Xmx64m Solution.java < input.txt
19605500130
36862281418

________________________________________________________
Executed in  812.17 millis    fish           external
   usr time    1.72 secs    497.00 micros    1.72 secs
   sys time    0.10 secs    260.00 micros    0.10 secs
*/

record Range(
        long from,
        long to) {

    Range(String str) {
        var parts = str.split("-");
        var from = Long.parseLong(parts[0]);
        var to = Long.parseLong(parts[1]);
        this(from, to);
    }

}

boolean allItemsAreEqual(List<String> list) {
    var ref = list.get(0);
    for (var i = 1; i < list.size(); i++) {
        if (!list.get(i).equals(ref)) {
            return false;
        }
    }
    return true;
}

boolean consistsOfRepetitions(String str, int maxGroups) {
    var strlen = str.length();
    maxGroups = (maxGroups == 0) ? strlen : maxGroups;
    for (var groups = 2; groups <= maxGroups; groups++) {
        if (strlen % groups != 0) {
            continue;
        }
        var sublen = strlen / groups;
        var substrs = new ArrayList<String>();
        for (var i = 0; i < groups; i++) {
            var substr = str.substring(i * sublen, (i + 1) * sublen);
            substrs.add(substr);
        }
        if (allItemsAreEqual(substrs)) {
            return true;
        }
    }
    return false;
}

long sumInvalidIDs(Range range, int maxGroups) {
    var sum = 0L;
    for (var i = range.from; i <= range.to; i++) {
        var str = String.valueOf(i);
        if (consistsOfRepetitions(str, maxGroups)) {
            sum += i;
        }
    }
    return sum;
}

void main() {
    var strs = IO.readln().split(",");
    var ranges = Arrays.stream(strs)
            .map(Range::new)
            .toList();
    var only2Repetitions = ranges.stream()
            .mapToLong(r -> sumInvalidIDs(r, 2))
            .sum();
    IO.println(only2Repetitions);
    var anyGroupOfRepetitions = ranges.stream()
            .mapToLong(r -> sumInvalidIDs(r, 0))
            .sum();
    IO.println(anyGroupOfRepetitions);
}
