package org.example.util;

import java.util.List;
import java.util.Random;

public final class Dictionary {

    private static final List<String> WORDS = List.of(
            "яблоко",
            "груша",
            "улыбка",
            "улица",
            "топ"
    );

    private static final Random random =  new Random();

    public static String getWord() {
        return WORDS.get(random.nextInt(WORDS.size()));
    }
}
