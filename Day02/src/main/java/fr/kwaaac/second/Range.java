package fr.kwaaac.second;

import java.util.stream.LongStream;

public record Range(long min, long max) {

    public static Range from(String range) {
        var tokens = range.split("-");
        return new Range(Long.parseLong(tokens[0]), Long.parseLong(tokens[1]));
    }

    private boolean isInvalid(String id) {
        for (int i = 2; i <= id.length(); i++) {
            if (id.length() % i != 0) continue;

            int cutLength = id.length() / i;

            var pattern = id.substring(0, cutLength);

            boolean flag = true;
            for (int j = 0, k = 0; j < i; j++, k += cutLength) {
                if (!id.substring(k, k + cutLength).equals(pattern)) {
                    flag = false;
                    break;
                }
            }

            if (flag) return true;
        }

        return false;
    }

    public long countInvalidIDs() {
        return LongStream.rangeClosed(min, max)
                .mapToObj(String::valueOf)
                .filter(this::isInvalid)
                .mapToLong(Long::parseLong)
                .sum();
    }
}
