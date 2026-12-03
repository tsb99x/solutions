/*
FIXME : This runtime and RAM stats are suboptimal!

time java -Xmx256m Part2.java < input.txt
207

________________________________________________________
Executed in   35.28 secs    fish           external
   usr time   88.10 secs  659.00 micros   88.10 secs
   sys time    0.63 secs  136.00 micros    0.63 secs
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

    private Set<String> simplify(Collection<String> molecules) {
        var minLength = Integer.MAX_VALUE;
        var result = new HashSet<String>();
        for (var oldMolecule : molecules) {
            for (var replacement : replacements.entrySet()) {
                var key = replacement.getKey();
                var idx = oldMolecule.indexOf(key);
                if (idx >= 0) {
                    for (var alt : replacement.getValue()) {
                        var newMolecule = new StringBuilder(oldMolecule)
                                .replace(idx, idx + key.length(), alt)
                                .toString();
                        if (newMolecule.length() < minLength) {
                            minLength = newMolecule.length();
                            result.clear();
                        }
                        if (newMolecule.length() == minLength) {
                            result.add(newMolecule);
                        }
                    }
                }
            }
        }
        return result;
    }

    int convergeToE() {
        var iterations = 0;
        var newMolecules = Set.of(molecule);
        while (!newMolecules.contains("e")) {
            newMolecules = simplify(newMolecules);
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
