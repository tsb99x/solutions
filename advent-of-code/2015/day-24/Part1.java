import java.util.ArrayList;

/*
time java -Xmx64m Part1.java < input.txt
11846773891

________________________________________________________
Executed in    4.15 secs    fish           external
   usr time    5.21 secs  470.00 micros    5.21 secs
   sys time    0.10 secs  177.00 micros    0.10 secs
*/

boolean increment(List<Integer> list, int boundMin, int boundMax) {
    for (int i = 0; i < list.size(); i++) {
        var x = list.get(i);
        if (x + 1 < boundMax) {
            list.set(i, x + 1);
            return true;
        }
        list.set(i, boundMin);
    }
    return false;
}

boolean inStrictRisingOrder(List<Integer> list) {
    for (int i = 0; i < list.size() - 1; i++) {
        if (list.get(i) >= list.get(i + 1)) {
            return false;
        }
    }
    return true;
}

long findBestEntanglement(List<Integer> boxes) {
    for (int i = 1; i < boxes.size() - 2; i++) {
        var slots = new ArrayList<Integer>();
        for (int j = 0; j < i; j++) {
            slots.add(j);
        }
        var properGroupOnes = new ArrayList<List<Integer>>();
        do {
            if (!inStrictRisingOrder(slots)) {
                continue;
            }
            var groupOne = slots.stream()
                    .map(boxes::get)
                    .toList();
            var groupOneSum = groupOne.stream()
                    .reduce(Integer::sum)
                    .get();
            var restOfBoxes = boxes.stream()
                    .filter(x -> !groupOne.contains(x))
                    .reduce(Integer::sum)
                    .get();
            if (groupOneSum * 2 == restOfBoxes) {
                properGroupOnes.add(groupOne);
            }
        } while (increment(slots, 0, boxes.size()));
        var entanglement = properGroupOnes.stream()
                .mapToLong(group -> group.stream()
                        .mapToLong(x -> x)
                        .reduce((a, b) -> a * b)
                        .getAsLong())
                .min();
        if (entanglement.isPresent()) {
            return entanglement.getAsLong();
        }
    }
    throw new IllegalStateException("Failed to find any solutions!");
}

void main() {
    var boxes = Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .map(Integer::parseInt)
            .toList();
    IO.println(findBestEntanglement(boxes));
}
