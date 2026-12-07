record Vec2(
        int x,
        int y) {

    Vec2 plus(Vec2 other) {
        var newX = x + other.x;
        var newY = y + other.y;
        return new Vec2(newX, newY);
    }

    Vec2 inBetweenWith(Vec2 other) {
        var newX = (x + other.x) / 2;
        var newY = (y + other.y) / 2;
        return new Vec2(newX, newY);
    }

}

void main() {
    var isAt = Pattern.compile("^(\\w+) is at (\\d{1,5}),(\\d{1,5})$");
    var isFrom = Pattern.compile("^(\\w+) is ([-+]?\\d{1,5}),([-+]?\\d{1,5}) from (\\w+)$");
    var isBetween = Pattern.compile("^(\\w+) is between (\\w+) and (\\w+)$");
    var instructions = new HashMap<String, Supplier<Vec2>>();
    Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .forEach(line -> {
                var m = isAt.matcher(line);
                if (m.find()) {
                    var what = m.group(1);
                    var x = Integer.parseInt(m.group(2));
                    var y = Integer.parseInt(m.group(3));
                    instructions.put(what, () -> new Vec2(x, y));
                    return;
                }
                m = isFrom.matcher(line);
                if (m.find()) {
                    var what = m.group(1);
                    var x = Integer.parseInt(m.group(2));
                    var y = Integer.parseInt(m.group(3));
                    var from = m.group(4);
                    instructions.put(what, () -> {
                        var offset = new Vec2(x, y);
                        var fromPos = instructions.get(from).get();
                        return fromPos.plus(offset);
                    });
                    return;
                }
                m = isBetween.matcher(line);
                if (m.find()) {
                    var what = m.group(1);
                    var a = m.group(2);
                    var b = m.group(3);
                    instructions.put(what, () -> {
                        var aPos = instructions.get(a).get();
                        var bPos = instructions.get(b).get();
                        return aPos.inBetweenWith(bPos);
                    });
                    return;
                }
                throw new IllegalStateException("Failed to parse line '" + line + "'!");
            });
    var shovelAt = instructions.get("SHOVEL").get();
    IO.println(shovelAt.x + "," + shovelAt.y);
}
