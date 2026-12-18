/* see: https://rosettacode.org/wiki/Letter_frequency

While this is not the best possible solution, it will work properly with Unicode codepoints.
The length of the input file must be less than 2GB; this solution doesn't support *very long* texts!

Emoji test:
    - Basic Multilingual Plane (U+0000 - U+FFFF): ☕ ☝ ⛅ ⛵ ⚓
    - Supplementary Multilingual Plane (U+10000 - U+1FFFF): 💻 👍 🔥 🎉 🍿

*/

void main() throws IOException {
    var path = Path.of("LetterFrequency.java");
    Files.readString(path)
            .codePoints()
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
