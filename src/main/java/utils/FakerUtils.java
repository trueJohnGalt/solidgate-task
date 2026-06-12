package utils;

import com.github.javafaker.Faker;

import java.util.Locale;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class FakerUtils {

    private static Faker instance;

    public static Faker get() {
        if (instance == null) {
            instance = new Faker(Locale.ENGLISH);
        }
        return instance;
    }
}
