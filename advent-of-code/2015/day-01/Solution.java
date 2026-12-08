/*
time java -Xmx64m Solution.java < input.txt
232
1783

________________________________________________________
Executed in  328.56 millis    fish           external
   usr time    1.03 secs    584.00 micros    1.03 secs
   sys time    0.08 secs    143.00 micros    0.08 secs
*/

class Santa {

    int floor = 0;
    int step = 0;
    Integer stepToBasement = null;

    void move(int instruction) {
        step++;
        switch (instruction) {
            case '(' -> floor++;
            case ')' -> floor--;
            default -> {
                /* NOOP */ }
        }
        if (floor < 0 && stepToBasement == null) {
            stepToBasement = step;
        }
    }

}

void main() {
    var santa = new Santa();
    IO.readln()
            .codePoints()
            .forEach(santa::move);
    IO.println(santa.floor);
    IO.println(santa.stepToBasement);
}
