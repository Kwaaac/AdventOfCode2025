package fr.kwaaac.first;

import java.util.stream.LongStream;

public record Range(long min, long max) {

    public static Range from(String range) {
        var tokens = range.split("-");
        return new Range(Long.parseLong(tokens[0]), Long.parseLong(tokens[1]));
    }

    public boolean isInvalid(String id) {
        if (id.length() % 2 == 1) return false;
        return id.substring(0, id.length() / 2).equals(id.substring(id.length() / 2));
    }

    public long countInvalidIDs() {
        return LongStream.rangeClosed(min, max)
                .mapToObj(String::valueOf)
                .filter(this::isInvalid)
                .mapToLong(Long::parseLong)
                .sum();
    }
}
