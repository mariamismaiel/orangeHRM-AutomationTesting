package utils;

import java.time.format.DateTimeFormatter;

public class RandomDataGenerator {
    private static final DateTimeFormatter defaultFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm a");

    public static String generateRandomString() {

        String timestamp = Long.toString(System.currentTimeMillis());
        return ("Test" + timestamp);
    }


}
