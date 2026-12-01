/*
time java -Xmx64m Part1.java
117946

________________________________________________________
Executed in  369.62 millis    fish           external
   usr time    1.18 secs    491.00 micros    1.17 secs
   sys time    0.12 secs    228.00 micros    0.12 secs
*/

void main() throws NoSuchAlgorithmException {
    var md5 = MessageDigest.getInstance("MD5");
    for (int i = 0; i < Integer.MAX_VALUE; i++) {
        var str = "ckczppom" + Integer.toString(i);
        var bytes = md5.digest(str.getBytes());
        var res = HexFormat.of().formatHex(bytes);
        if (res.startsWith("00000")) {
            IO.println(i);
            return;
        }
        md5.reset();
    }
    IO.println("Failed to find MD5 with leading zeroes!");
}
