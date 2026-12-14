/* see: https://rosettacode.org/wiki/Letter_frequency

While this is not the best possible solution, it will work properly with Unicode codepoints.
There is an assumption that each line will be ending with the system-specific newline symbol (%n).
The length of the input line must be adequate; this solution doesn't support *very long* lines!

*/

void main() throws IOException {
    // Emoji test:
    // - Basic Multilingual Plane (U+0000 - U+FFFF): ☕ ☝ ⛅ ⛵ ⚓
    // - Supplementary Multilingual Plane (U+10000 - U+1FFFF): 💻 👍 🔥 🎉 🍿
    var path = Paths.get("LetterFrequency.java");
    try (var lines = Files.lines(path)) {
        lines.map("%s%n"::formatted)
                .flatMapToInt(String::codePoints)
                .boxed()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .forEach(kv -> {
                    IO.print("%6d = ".formatted(kv.getValue()));
                    var codePoint = kv.getKey();
                    IO.println(Character.isISOControl(codePoint)
                            ? "U+%04X".formatted(codePoint)
                            : Character.toString(codePoint));
                });
    }
}
