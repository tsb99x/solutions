import java.util.ArrayList;
import java.util.PrimitiveIterator;

// FIXME : Rewrite to array?
// FIXME : Ensuring rising order will speed up things too...
// No size change expected here...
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

long findBestEntanglement(List<Integer> boxes, int numberOfGroups) {
    var restBoxesGroups = numberOfGroups - 1;
    for (int i = 1; i < boxes.size() - restBoxesGroups; i++) {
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
            if (groupOneSum * restBoxesGroups != restOfBoxes) {
                continue;
            }
            properGroupOnes.add(groupOneSet);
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
    IO.println(findBestEntanglement(boxes, 4));
}
