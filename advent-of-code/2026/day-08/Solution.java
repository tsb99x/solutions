/*
time java -Xmx64m Solution.java
hnnrsmtrnbhrpsmh

________________________________________________________
Executed in  313.69 millis    fish           external
   usr time  946.17 millis    0.00 micros  946.17 millis
   sys time   69.96 millis  831.00 micros   69.13 millis
*/

void main() {
    var seed = "ntrhmspb";
    var passwordStart = 1383;
    var passwordLength = 16;
    var sb = new StringBuilder(seed);
    var i = 0;
    while (sb.length() < passwordStart + passwordLength) {
        var copy = sb.substring(i, i + i + 1);
        var rev = new StringBuilder(copy).reverse();
        sb.append(rev);
        i++;
    }
    var password = sb.substring(passwordStart - 1, (passwordStart - 1) + passwordLength);
    IO.println(password);
}
