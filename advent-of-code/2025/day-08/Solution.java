/*
time java -Xmx64m Solution.java < input.txt
129564
42047840

________________________________________________________
Executed in  434.98 millis    fish           external
   usr time    1.41 secs    395.00 micros    1.41 secs
   sys time    0.10 secs    197.00 micros    0.10 secs
*/

record Box(
        int x,
        int y,
        int z) {

    Box(String line) {
        var parts = line.split(",");
        this(
                Integer.parseInt(parts[0]),
                Integer.parseInt(parts[1]),
                Integer.parseInt(parts[2]));
    }

}

record Link(
        Box a,
        Box b,
        double distance) {

    Link(Box a, Box b) {
        var x = (double) a.x - b.x;
        var y = (double) a.y - b.y;
        var z = (double) a.z - b.z;
        var d = Math.sqrt(x * x + y * y + z * z);
        this(a, b, d);
    }
}

Queue<Link> traceLinks(List<Box> boxes) {
    var links = new PriorityQueue<Link>(Comparator.comparing(Link::distance));
    for (var i = 0; i < boxes.size(); i++) {
        for (var j = i + 1; j < boxes.size(); j++) {
            var a = boxes.get(i);
            var b = boxes.get(j);
            links.add(new Link(a, b));
        }
    }
    return links;
}

Link connectBoxes(Queue<Link> links, List<List<Box>> circuits) {
    var link = links.poll();
    List<Box> circuitOfA = null;
    List<Box> circuitOfB = null;
    for (var circuit : circuits) {
        if (circuit.contains(link.a)) {
            circuitOfA = circuit;
        }
        if (circuit.contains(link.b)) {
            circuitOfB = circuit;
        }
    }
    if (circuitOfA == null && circuitOfB == null) {
        var circuit = new ArrayList<Box>(List.of(link.a, link.b));
        circuits.add(circuit);
    } else if (circuitOfA == null && circuitOfB != null) {
        circuitOfB.add(link.a);
    } else if (circuitOfB == null && circuitOfA != null) {
        circuitOfA.add(link.b);
    } else if (circuitOfA != circuitOfB) {
        circuitOfA.addAll(circuitOfB);
        circuits.remove(circuitOfB);
    }
    return link;
}

void main() {
    var boxes = Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .map(Box::new)
            .toList();
    var links = traceLinks(boxes);
    var circuits = new ArrayList<List<Box>>();
    for (var i = 0; i < 1000; i++) {
        connectBoxes(links, circuits);
    }
    var mult = circuits.stream()
            .map(List::size)
            .sorted(Comparator.reverseOrder())
            .limit(3)
            .reduce(1, (a, b) -> a * b);
    IO.println(mult);
    Link last = null;
    while (circuits.getFirst().size() != boxes.size()) {
        last = connectBoxes(links, circuits);
    }
    IO.println(last.a.x * last.b.x);
}
