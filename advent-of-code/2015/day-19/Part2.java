/*
FIXME : This runtime stats are suboptimal!
FIXME : RAM usage is egregious!

time java -Xmx1024m Part2.java < input.txt
207

________________________________________________________
Executed in   14.46 secs    fish           external
   usr time  318.98 secs    0.00 millis  318.98 secs
   sys time   15.68 secs    1.70 millis   15.67 secs
 */

class Chemistry {

    private static final Pattern REPLACEMENT = Pattern.compile(
            "^(\\w+) => (\\w+)$");

    private final Map<String, List<String>> replacements = new HashMap<>();
    private String molecule;

    void parseReplacement(String line) {
        var matcher = REPLACEMENT.matcher(line);
        if (!matcher.find()) {
            throw new IllegalArgumentException("Failed to parse line '" + line + "'!");
        }
        replacements.computeIfAbsent(matcher.group(2), _ -> new ArrayList<>())
                .add(matcher.group(1));
    }

    void parseMolecule(String line) {
        molecule = line;
    }

    private Map<Integer, List<String>> simplify(Collection<String> molecules) {
        return molecules.parallelStream()
                .unordered()
                .<String>mapMulti((oldMolecule, next) -> {
                    for (var replacement : replacements.entrySet()) {
                        var key = replacement.getKey();
                        var idx = oldMolecule.indexOf(key);
                        if (idx >= 0) {
                            for (var alt : replacement.getValue()) {
                                var newMolecule = new StringBuilder(oldMolecule)
                                        .replace(idx, idx + key.length(), alt)
                                        .toString();
                                next.accept(newMolecule);
                            }
                        }
                    }
                })
                .distinct()
                .collect(Collectors.groupingBy(String::length));
    }

    int convergeToE() {
        var iterations = 0;
        var newMolecules = List.of(molecule);
        while (!newMolecules.contains("e")) {
            var grouped = simplify(newMolecules);
            var minLength = grouped.keySet().stream()
                    .min(Integer::compare)
                    .get();
            newMolecules = grouped.get(minLength);
            iterations++;
        }
        return iterations;
    }

}

void main() {
    var chemistry = new Chemistry();
    Stream.generate(IO::readln)
            .takeWhile(s -> !s.isBlank())
            .forEach(chemistry::parseReplacement);
    chemistry.parseMolecule(IO.readln());
    IO.println(chemistry.convergeToE());
}
