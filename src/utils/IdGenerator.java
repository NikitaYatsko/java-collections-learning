package utils;

import java.util.Random;

public class IdGenerator {
    private static final Integer MAX = 1000;
    private static final Integer MIN = 1;

    public static Integer generateId() {
        Random random = new Random();
        return random.nextInt(MAX) + MIN;
    }
}
