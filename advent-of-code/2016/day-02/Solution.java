/*
time java -Xmx64m Solution.java < input.txt
92435
C1A88

________________________________________________________
Executed in  358.55 millis    fish           external
   usr time    1.13 secs      0.00 micros    1.13 secs
   sys time    0.08 secs    588.00 micros    0.08 secs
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

    final String[][] buttons;

    Vec2 pos;

    Keypad(String[][] buttons) {
        this.buttons = buttons;
        initPosAtButton("5");
    }

    void initPosAtButton(String button) {
        for (var i = 0; i < buttons.length; i++) {
            for (var j = 0; j < buttons[i].length; j++) {
                if (buttons[i][j].equals(button)) {
                    pos = new Vec2(j, i);
                    return;
                }
            }
        }
    }

    String atButton(Vec2 v) {
        return buttons[v.y][v.x];
    }

    void move(int codepoint) {
        var direction = switch (codepoint) {
            case 'U' -> new Vec2(0, -1);
            case 'D' -> new Vec2(0, 1);
            case 'L' -> new Vec2(-1, 0);
            case 'R' -> new Vec2(1, 0);
            default -> throw new IllegalArgumentException();
        };
        var nextPos = pos.plus(direction)
                .clamp(0, buttons.length - 1, 0, buttons[0].length - 1);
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
