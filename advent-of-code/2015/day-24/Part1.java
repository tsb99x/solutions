import java.util.ArrayList;

/*
time java Part1.java < input.txt
11846773891

________________________________________________________
Executed in  160.78 secs    fish           external
   usr time  162.53 secs  402.00 micros  162.53 secs
   sys time    0.70 secs  292.00 micros    0.70 secs
*/

// FIXME : Rewrite to array?
// No size change expected here...
// FIXME : Ensuring rising order will speed up things too...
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

long findBestEntanglement(List<Integer> boxes) {
    for (int i = 1; i < boxes.size() - 2; i++) {
        var slots = new ArrayList<Integer>();
        for (int j = 0; j < i; j++) {
            slots.add(j);
        }
        var properGroupOnes = new HashSet<Set<Integer>>();
        do {
            var groupOne = slots.stream()
                    .map(boxes::get)
                    .toList();
            var groupOneSet = new HashSet<>(groupOne);
            if (groupOneSet.size() != groupOne.size()) {
                continue;
            }
            var groupOneSum = groupOneSet.stream()
                    .reduce(Integer::sum)
                    .get();
            var restOfBoxes = boxes.stream()
                    .filter(x -> !groupOneSet.contains(x))
                    .reduce(Integer::sum)
                    .get();
            if (groupOneSum * 2 == restOfBoxes) {
                properGroupOnes.add(groupOneSet);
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
            .sorted()
            .toList();
    IO.println(findBestEntanglement(boxes));
}
