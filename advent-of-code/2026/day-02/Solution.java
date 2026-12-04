/*
time java -Xmx64m Solution.java < input.txt
3411
5623

________________________________________________________
Executed in  341.14 millis    fish           external
   usr time    1.14 secs      0.00 micros    1.14 secs
   sys time    0.10 secs    589.00 micros    0.10 secs
*/

int distanceTraveled(List<Integer> instructions) {
    var waypoints = Stream.generate(() -> "roygbv")
            .flatMapToInt(String::codePoints)
            .skip(1)
            .iterator();
    var distance = 0;
    for (var instruction : instructions) {
        while (waypoints.nextInt() != instruction) {
            distance++;
        }
        distance++;
    }
    return distance;
}

void main() {
    var input = IO.readln();
    var instructions = input.chars()
            .mapToObj(x -> x)
            .toList();
    IO.println(distanceTraveled(instructions));
    var priority = "rvbgyo";
    var optimizedInstructions = input.chars()
            .mapToObj(x -> x)
            .sorted((a, b) -> {
                var prioA = priority.indexOf(a);
                var prioB = priority.indexOf(b);
                return Integer.compare(prioA, prioB);
            })
            .toList();
    IO.println(distanceTraveled(optimizedInstructions));
}
