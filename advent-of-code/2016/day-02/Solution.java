/*
time java -Xmx64m Solution.java < input.txt
92435
C1A88

________________________________________________________
Executed in  359.84 millis    fish           external
   usr time    1.20 secs    464.00 micros    1.20 secs
   sys time    0.15 secs    211.00 micros    0.15 secs
*/

record Vec2(int x, int y) {

    Vec2 plus(Vec2 other) {
        return new Vec2(x + other.x, y + other.y);
    }

    Vec2 clamp(int minX, int maxX, int minY, int maxY) {
        return new Vec2(Math.clamp(x, minX, maxX), Math.clamp(y, minY, maxY));
    }

}

class Keypad {

    static final Map<Integer, Vec2> MOVES = Map.of(
            (int) 'U', new Vec2(0, -1),
            (int) 'D', new Vec2(0, 1),
            (int) 'L', new Vec2(-1, 0),
            (int) 'R', new Vec2(1, 0));

    final String[][] buttons;

    Vec2 pos;

    Keypad(String[][] buttons) {
        this.buttons = buttons;
        for (var i = 0; i < buttons.length; i++) {
            for (var j = 0; j < buttons[i].length; j++) {
                if (buttons[i][j].equals("5")) {
                    pos = new Vec2(j, i);
                }
            }
        }
    }

    String atButton(Vec2 v) {
        return buttons[v.y][v.x];
    }

    void move(int codepoint) {
        var nextPos = pos.plus(MOVES.get(codepoint))
                .clamp(0, buttons.length - 1, 0, buttons.length - 1);
        if (!atButton(nextPos).equals("#")) {
            pos = nextPos;
        }
    }

    String findCode(List<String> lines) {
        return lines.stream()
                .map(line -> {
                    line.codePoints().forEach(this::move);
                    return buttons[pos.y][pos.x];
                })
                .collect(Collectors.joining());
    }

}

void main() {
    var lines = Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .toList();
    var basicKeypad = new Keypad(new String[][] {
            { "1", "2", "3" },
            { "4", "5", "6" },
            { "7", "8", "9" },
    });
    IO.println(basicKeypad.findCode(lines));
    var advancedKeypad = new Keypad(new String[][] {
            { "#", "#", "1", "#", "#" },
            { "#", "2", "3", "4", "#" },
            { "5", "6", "7", "8", "9" },
            { "#", "A", "B", "C", "#" },
            { "#", "#", "D", "#", "#" },
    });
    IO.println(advancedKeypad.findCode(lines));
}
