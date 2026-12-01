/*
time java -Xmx64m Part2.java < input.txt
1783

________________________________________________________
Executed in  316.46 millis    fish           external
   usr time  941.44 millis  419.00 micros  941.02 millis
   sys time   90.58 millis  178.00 micros   90.40 millis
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
    IO.println(santa.stepToBasement);
}
