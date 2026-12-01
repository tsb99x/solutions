/*
time java -Xmx64m Part1.java < input.txt
232

________________________________________________________
Executed in  321.74 millis    fish           external
   usr time    1.01 secs    427.00 micros    1.01 secs
   sys time    0.08 secs    184.00 micros    0.08 secs
*/

class Santa {

    int floor = 0;

    void move(int instruction) {
        switch (instruction) {
            case '(' -> floor++;
            case ')' -> floor--;
            default -> {
                /* NOOP */ }
        }
    }

}

void main() {
    var santa = new Santa();
    IO.readln()
            .codePoints()
            .forEach(santa::move);
    IO.println(santa.floor);
}
