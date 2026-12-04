/*
time java -Xmx64m Solution.java < input.txt
8135
1782

________________________________________________________
Executed in  574.88 millis    fish           external
   usr time    1.74 secs      0.00 micros    1.74 secs
   sys time    0.12 secs    658.00 micros    0.12 secs
*/

List<Integer> fillIn(List<Integer> a, List<Integer> b) {
    var res = new ArrayList<Integer>();
    for (var i = 0; i < a.size(); i++) {
        var elA = (int) a.get(i);
        var elB = (i >= b.size()) ? '?' : b.get(i);
        if (elA == elB) {
            res.add(elA);
        } else {
            if (elA == '?') {
                res.add(elB);
            } else if (elB == '?') {
                res.add(elA);
            } else {
                return List.of();
            }
        }
    }
    return res;
}

int smallestFoldSize(String barcode) {
    for (int n = 1; n < barcode.length(); n++) {
        var initial = Stream.generate(() -> (int) '?')
                .limit(n)
                .toList();
        var fold = barcode.codePoints()
                .mapToObj(x -> x)
                .gather(Gatherers.windowFixed(n))
                .reduce(initial, this::fillIn);
        if (!fold.isEmpty()) {
            return fold.size();
        }
    }
    return barcode.length();
}

void main() {
    var barcodes = Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .toList();
    var totalNumberOfInstructions = barcodes.stream()
            .mapToInt(this::smallestFoldSize)
            .sum();
    IO.println(totalNumberOfInstructions);
    var giantBarcode = String.join("", barcodes);
    IO.println(smallestFoldSize(giantBarcode));
}
