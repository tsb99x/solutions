/*
time java -Xmx64m Part1.java < input.txt
2565

________________________________________________________
Executed in  360.67 millis    fish           external
   usr time    1.18 secs      0.00 micros    1.18 secs
   sys time    0.09 secs    766.00 micros    0.09 secs
*/

record House(
        int x,
        int y) {
}

class Santa {

    private int x = 0;
    private int y = 0;

    House move(int ch) {
        switch (ch) {
            case '>' -> x++;
            case '<' -> x--;
            case '^' -> y--;
            case 'v' -> y++;
            default -> {
                /* NOOP */ }
        }
        return new House(x, y);
    }

}

void main() {
    var santa = new Santa();
    var houses = IO.readln()
            .codePoints()
            .mapToObj(santa::move)
            .distinct()
            .count();
    IO.println(houses);
}
