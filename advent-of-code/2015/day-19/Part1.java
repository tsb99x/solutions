/*
time java -Xmx64m Part1.java < input.txt
576

________________________________________________________
Executed in  369.86 millis    fish           external
   usr time    1.21 secs    926.00 micros    1.21 secs
   sys time    0.06 secs      0.00 micros    0.06 secs
*/

class Chemistry {

    private static final Pattern REPLACEMENT = Pattern.compile(
            "^(\\w+) => (\\w+)$");
    private static final Pattern PARTS = Pattern.compile(
            "([A-Z][a-z]*)");

    private final Map<String, List<String>> replacements = new HashMap<>();
    private String[] molecule;

    void parseReplacement(String line) {
        var matcher = REPLACEMENT.matcher(line);
        if (!matcher.find()) {
            throw new IllegalArgumentException("Failed to parse line '" + line + "'!");
        }
        replacements.computeIfAbsent(matcher.group(1), _ -> new ArrayList<>())
                .add(matcher.group(2));
    }

    void parseMolecule(String line) {
        molecule = PARTS.matcher(line)
                .results()
                .map(MatchResult::group)
                .toArray(String[]::new);
    }

    int countVariations() {
        var variations = new HashSet<String>();
        for (var i = 0; i < molecule.length; i++) {
            var alts = replacements.getOrDefault(molecule[i], List.of());
            for (var alt : alts) {
                var newMolecule = molecule.clone();
                newMolecule[i] = alt;
                var str = String.join("", newMolecule);
                variations.add(str);
            }
        }
        return variations.size();
    }

}

void main() {
    var chemistry = new Chemistry();
    Stream.generate(IO::readln)
            .takeWhile(s -> !s.isBlank())
            .forEach(chemistry::parseReplacement);
    chemistry.parseMolecule(IO.readln());
    IO.println(chemistry.countVariations());
}
