/*
time java -Xmx64m Solution.java < input.txt
278221
267

________________________________________________________
Executed in  424.76 millis    fish           external
   usr time    1.53 secs      0.00 micros    1.53 secs
   sys time    0.09 secs    563.00 micros    0.09 secs
*/

record RoomInfo(String encryptedName, int sectorId, String checksum) {

    static final Pattern ROOM_REGEX = Pattern.compile("^([a-z-]+)-(\\d+)\\[([a-z]+)\\]$");

    RoomInfo(String line) {
        var matcher = ROOM_REGEX.matcher(line);
        matcher.find();
        var encryptedName = matcher.group(1);
        var sectorId = Integer.parseInt(matcher.group(2));
        var checksum = matcher.group(3);
        this(encryptedName, sectorId, checksum);
    }

    boolean isRealRoom() {
        var codepointFrequency = encryptedName.replace("-", "")
                .codePoints()
                .mapToObj(Character::toString)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        var result = codepointFrequency.entrySet()
                .stream()
                .sorted(Comparator.comparing(Map.Entry<String, Long>::getValue).reversed()
                        .thenComparing(Map.Entry::getKey))
                .map(Map.Entry::getKey)
                .limit(5)
                .collect(Collectors.joining());
        return result.equals(checksum);
    }

    String decryptedName() {
        return encryptedName.codePoints()
                .map(codepoint -> switch (codepoint) {
                    case '-' -> sectorId % 2 == 0 ? '-' : ' ';
                    default -> ((codepoint - 'a') + sectorId) % 26 + 'a';
                })
                .mapToObj(Character::toString)
                .collect(Collectors.joining());
    }

}

void main() {
    var lines = Stream.generate(IO::readln)
            .takeWhile(Objects::nonNull)
            .toList();
    var realRooms = lines.stream()
            .map(RoomInfo::new)
            .filter(RoomInfo::isRealRoom)
            .toList();
    var sectorsSum = realRooms.stream()
            .mapToInt(RoomInfo::sectorId)
            .sum();
    IO.println(sectorsSum);
    var storageSectorId = realRooms.stream()
            .filter(r -> r.decryptedName().equals("northpole object storage"))
            .mapToInt(RoomInfo::sectorId)
            .findFirst()
            .orElseThrow();
    IO.println(storageSectorId);
}
