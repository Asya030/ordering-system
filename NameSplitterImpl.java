package datamodel;

import java.util.Optional;

final class NameSplitterImpl implements NameSplitter {

    /* ========= Singleton ========= */

    private static final NameSplitterImpl INSTANCE = new NameSplitterImpl();

    private NameSplitterImpl() {}

    static NameSplitter getInstance() {
        return INSTANCE;
    }

    /* ========= Logic ========= */

    @Override
    public Optional<SplitName> split(String input) {

        if (input == null) return Optional.empty();

        String name = input.trim();
        if (name.isEmpty()) return Optional.empty();

        // remove surrounding quotes
        name = name.replaceAll("^[\"']+|[\"']+$", "").trim();

        // normalize whitespace
        name = name.replaceAll("\\s+", " ");

        String last;
        String first;

        if (name.contains(",") || name.contains(";")) {
            String[] parts = name.split("[,;]", 2);
            last = parts[0].trim();
            first = parts.length > 1 ? parts[1].trim() : "";
        } else {
            String[] parts = name.split(" ");
            if (parts.length < 2) return Optional.empty();

            last = parts[parts.length - 1];
            first = String.join(" ",
                    java.util.Arrays.copyOf(parts, parts.length - 1));
        }

        if (last.isEmpty()) return Optional.empty();

        return Optional.of(new SplitName(last, first));
    }
}
