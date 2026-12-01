/*
time java -Xmx64m Part1.java < input.txt
1638

________________________________________________________
Executed in  342.04 millis    fish           external
   usr time    1.10 secs    925.00 micros    1.10 secs
   sys time    0.09 secs      0.00 micros    0.09 secs
*/

// FIXME : suboptimal?
List<List<Integer>> combinations(Collection<Integer> containers, int litersToFill) {
    var result = new ArrayList<List<Integer>>();
    var containersLeft = new ArrayList<>(containers);
    for (var container : containers) {
        var newLimit = litersToFill - container;
        if (newLimit < 0) {
            continue;
        }
        containersLeft.remove(container);
        for (var variant : combinations(containersLeft, newLimit)) {
            variant.add(container);
            result.add(variant);
        }
    }
    if (result.isEmpty() && litersToFill == 0) {
        result.add(new ArrayList<>());
    }
    return result;
}

void main() {
    var containers = Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .map(Integer::parseInt)
            .toList();
    var uniqueCombinations = combinations(containers, 150);
    IO.println(uniqueCombinations.size());
}
