import java.util.stream.LongStream;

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
