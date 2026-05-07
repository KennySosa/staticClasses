package com.pularsight;

public class NameFormatter {

    // Private constructor prevents instantiation — this is a static-only
    private NameFormatter() {
        throw new UnsupportedOperationException("NameFormatter is a static utility class and cannot be instantiated.");
    }

    public static String format(String firstName, String lastName) {
        if (firstName == null || firstName.isBlank()) {
            throw new IllegalArgumentException("First name is required.");
        }
        if (lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException("Last name is required.");
        }

        return lastName.trim() + ", " + firstName.trim();
    }

    public static String format(String prefix, String firstName, String middleName, String lastName, String suffix) {
        if (firstName == null || firstName.isBlank()) {
            throw new IllegalArgumentException("First name is required.");
        }
        if (lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException("Last name is required.");
        }

        StringBuilder sb = new StringBuilder();
        sb.append(lastName.trim()).append(", ");

        // Append prefix
        if (prefix != null && !prefix.isBlank()) {
            sb.append(prefix.trim()).append(" ");
        }

        sb.append(firstName.trim());

        // Append middle name
        if (middleName != null && !middleName.isBlank()) {
            sb.append(" ").append(middleName.trim());
        }

        // Append suffix
        if (suffix != null && !suffix.isBlank()) {
            sb.append(", ").append(suffix.trim());
        }

        return sb.toString();
    }
    public static String format(String fullName) {
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Full name is required.");
        }

        // Split on comma to separate suffix from the rest
        String suffix = null;
        String namePart = fullName.trim();

        if (namePart.contains(",")) {
            int commaIndex = namePart.indexOf(",");
            suffix = namePart.substring(commaIndex + 1).trim();
            namePart = namePart.substring(0, commaIndex).trim();
            if (suffix.isBlank()) {
                suffix = null;
            }
        }

        // Split remaining tokens into words
        String[] tokens = namePart.split("\\s+");

        // Known prefixes to detect
        String[] knownPrefixes = {"Mr.", "Mrs.", "Miss.", "Ms.", "Dr.", "Prof."};

        String prefix = null;
        int startIndex = 0;

        // Check if first token is a prefix
        if (tokens.length > 0 && isPrefix(tokens[0], knownPrefixes)) {
            prefix = tokens[0];
            startIndex = 1;
        }

        // After optional prefix: FirstName [MiddleName] LastName
        // We need at least firstName + lastName remaining
        int remaining = tokens.length - startIndex;

        if (remaining < 2) {
            // Only one token after prefix (or no prefix) — treat as firstName only, no lastName
            throw new IllegalArgumentException(
                    "Full name must contain at least a first and last name. Input: \"" + fullName + "\"");
        }

        String firstName;
        String middleName = null;
        String lastName;

        if (remaining == 2) {
            // FirstName LastName
            firstName = tokens[startIndex];
            lastName = tokens[startIndex + 1];
        } else {
            // FirstName MiddleName(s) LastName
            firstName = tokens[startIndex];
            lastName = tokens[tokens.length - 1];
            // Everything between firstName and lastName is middle name(s)
            StringBuilder middle = new StringBuilder();
            for (int i = startIndex + 1; i < tokens.length - 1; i++) {
                if (middle.length() > 0) middle.append(" ");
                middle.append(tokens[i]);
            }
            middleName = middle.toString();
        }

        return format(prefix, firstName, middleName, lastName, suffix);
    }
//da private helpers
    private static boolean isPrefix(String token, String[] knownPrefixes) {
        for (String p : knownPrefixes) {
            if (p.equalsIgnoreCase(token)) {
                return true;
            }
        }
        return false;
    }
}