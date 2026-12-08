/*
time java -Xmx64m Solution.java < input.txt
2565
2639

________________________________________________________
Executed in  369.81 millis    fish           external
   usr time    1.24 secs    368.00 micros    1.24 secs
   sys time    0.08 secs    213.00 micros    0.08 secs
*/

record House(
        int x,
        int y) {
}

class Santa {

    int x = 0;
    int y = 0;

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

long uniqueHouses(List<Santa> santas, String instructions) {
    var selection = santas;
    return instructions.codePoints()
            .mapToObj(ch -> {
                var house = selection.get(0).move(ch);
                Collections.rotate(selection, 1);
                return house;
            })
            .distinct()
            .count();
}

void main() {
    var instructions = IO.readln();
    var partOneTeam = Arrays.asList(new Santa());
    IO.println(uniqueHouses(partOneTeam, instructions));
    var partTwoTeam = Arrays.asList(new Santa(), new Santa());
    IO.println(uniqueHouses(partTwoTeam, instructions));
}
