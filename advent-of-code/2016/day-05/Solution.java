/* FIXME : This solution does work, but I do not like the style!
time java -Xmx64m Solution.java
f97c354d
863dde27

________________________________________________________
Executed in    4.24 secs    fish           external
   usr time    5.55 secs  531.00 micros    5.55 secs
   sys time    0.15 secs  122.00 micros    0.15 secs
*/

MessageDigest getMD5() {
    try {
        return MessageDigest.getInstance("MD5");
    } catch (NoSuchAlgorithmException ex) {
        throw new IllegalStateException("Failed to find MD5 algorithm!", ex);
    }
}

// FIXME : Base MD5 iteration might be extracted to separate method
// FIXME : This method can be backported to AoC 2015 day 4
String findSeqPassword(String prefix) {
    var md5 = getMD5();
    return IntStream.range(0, Integer.MAX_VALUE)
            .mapToObj(i -> {
                md5.reset();
                var str = prefix + i;
                var bytes = md5.digest(str.getBytes());
                return HexFormat.of().formatHex(bytes);
            })
            .filter(s -> s.startsWith("00000"))
            .limit(8)
            .map(s -> s.substring(5, 6))
            .collect(Collectors.joining());
}

String findPosPassword(String prefix) {
    var md5 = getMD5();
    var password = new String[8];
    IntStream.range(0, Integer.MAX_VALUE)
            .mapToObj(i -> {
                md5.reset();
                var str = prefix + i;
                var bytes = md5.digest(str.getBytes());
                return HexFormat.of().formatHex(bytes);
            })
            .filter(s -> s.startsWith("00000")
                    && s.substring(5, 6).matches("[0-7]"))
            .takeWhile(_ -> !Arrays.asList(password)
                    .stream()
                    .allMatch(s -> s != null))
            .forEach(s -> {
                var p = Integer.parseInt(s.substring(5, 6));
                if (password[p] == null) {
                    password[p] = s.substring(6, 7);
                }
            });
    return String.join("", password);
}

void main() {
    var prefix = "reyedfim";
    var seqPassword = findSeqPassword(prefix);
    IO.println(seqPassword);
    var posPassword = findPosPassword(prefix);
    IO.println(posPassword);
}
