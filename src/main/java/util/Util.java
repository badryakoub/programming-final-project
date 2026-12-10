package util;

import java.util.Locale;

public class Util {
    public static String toTitleCase(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder result = new StringBuilder();

        for (String word : str.trim().split(" +")) {
            if (!word.isEmpty()) {
                if (result.length() > 0) {
                    result.append(' ');
                }

                result.append(Character.toUpperCase(word.charAt(0)));
                result.append(word.substring(1).toLowerCase(Locale.ROOT));
            }
        }
        return result.toString();
    }
}