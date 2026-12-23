/*
time java -Xmx64m Solution.java < input.txt
232
1783

________________________________________________________
Executed in  324.83 millis    fish           external
   usr time  997.18 millis  417.00 micros  996.76 millis
   sys time   74.99 millis  139.00 micros   74.86 millis
*/

class Santa {

    int floor = 0;
    int step = 0;
    int stepToBasement = -1;

    void move(int instruction) {
        step++;
        floor += switch (instruction) {
            case '(' -> 1;
            case ')' -> -1;
            default -> throw new IllegalArgumentException("Unknown instruction '%s'!"
                    .formatted(instruction));
        };
        if (floor < 0 && stepToBasement == -1) {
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
