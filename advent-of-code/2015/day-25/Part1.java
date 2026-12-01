/*
time java -Xmx64m Part1.java < input.txt
19980801

________________________________________________________
Executed in  368.83 millis    fish           external
   usr time    1.09 secs      0.00 micros    1.09 secs
   sys time    0.06 secs    941.00 micros    0.06 secs
*/

int idxFor(int row, int col) {
    var batchN = row + col - 1;
    var batchIdx = col - 1;
    return IntStream.range(1, batchN).sum() + batchIdx;
}

void main() {
    LongStream.iterate(2015_11_25L, x -> x * 252_533 % 33_554_393)
            .skip(idxFor(2947, 3029))
            .findFirst()
            .ifPresent(IO::println);
}
