/*
time java -Xmx64m Solution.java
117946
3938038

________________________________________________________
Executed in  848.02 millis    fish           external
   usr time    1.76 secs    642.00 micros    1.76 secs
   sys time    0.07 secs    208.00 micros    0.07 secs
*/

MessageDigest getMD5() {
    try {
        return MessageDigest.getInstance("MD5");
    } catch (NoSuchAlgorithmException ex) {
        throw new IllegalStateException("Failed to find MD5 algorithm!", ex);
    }
}

int findMD5WithPrefix(String prefix, String target) {
    var md5 = getMD5();
    for (var i = 0; i < Integer.MAX_VALUE; i++) {
        md5.reset();
        var str = prefix + i;
        var bytes = md5.digest(str.getBytes());
        var res = HexFormat.of().formatHex(bytes);
        if (res.startsWith(target)) {
            return i;
        }
    }
    throw new IllegalArgumentException("Failed to find MD5 with prefix of '%s'!".formatted(target));
}

void main() {
    var prefix = "ckczppom";
    var fiveZeros = findMD5WithPrefix(prefix, "00000");
    IO.println(fiveZeros);
    var sixZeros = findMD5WithPrefix(prefix, "000000");
    IO.println(sixZeros);
}
