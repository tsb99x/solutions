/*
time java -Xmx64m Solution.java < input.txt
agmwzecr
owlaxqvq

________________________________________________________
Executed in  301.93 millis    fish           external
   usr time  929.50 millis  780.00 micros  928.72 millis
   sys time   71.10 millis    0.00 micros   71.10 millis
*/

// FIXME : This is an alternative style to streams...
// I need to think whether this is good or not...
void main() {
    char[][] frequencies = null;
    String line = null;
    while ((line = IO.readln()) != null) {
        if (frequencies == null) {
            frequencies = new char[line.length()][26];
        }
        for (var i = 0; i < line.length(); i++) {
            var character = line.charAt(i) - 'a';
            frequencies[i][character]++;
        }
    }
    var mostLikely = new char[frequencies.length];
    var lessLikely = new char[frequencies.length];
    for (var i = 0; i < frequencies.length; i++) {
        var max = 0;
        var min = Integer.MAX_VALUE;
        for (var j = 0; j < frequencies[i].length; j++) {
            if (frequencies[i][j] > max) {
                max = frequencies[i][j];
                mostLikely[i] = (char) ('a' + j);
            }
            if (frequencies[i][j] < min) {
                min = frequencies[i][j];
                lessLikely[i] = (char) ('a' + j);
            }
        }
    }
    IO.println(new String(mostLikely));
    IO.println(new String(lessLikely));
}
