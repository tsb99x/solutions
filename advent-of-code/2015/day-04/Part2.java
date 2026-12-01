/*
time java -Xmx64m Part2.java
3938038

________________________________________________________
Executed in  807.33 millis    fish           external
   usr time    1.67 secs      0.00 micros    1.67 secs
   sys time    0.10 secs    819.00 micros    0.10 secs
*/

void main() throws NoSuchAlgorithmException {
    var md5 = MessageDigest.getInstance("MD5");
    for (int i = 0; i < Integer.MAX_VALUE; i++) {
        var str = "ckczppom" + Integer.toString(i);
        var bytes = md5.digest(str.getBytes());
        var res = HexFormat.of().formatHex(bytes);
        if (res.startsWith("000000")) {
            IO.println(i);
            return;
        }
        md5.reset();
    }
    IO.println("Failed to find MD5 with leading zeroes!");
}
