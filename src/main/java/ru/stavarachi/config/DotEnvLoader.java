package ru.stavarachi.config;

import io.github.cdimascio.dotenv.Dotenv;
import lombok.Getter;

public final class DotEnvLoader {
    private final Dotenv dotenv = Dotenv.configure()
            .ignoreIfMissing()
            .load();

    private String get(String key) {
        String result = dotenv.get(key);

        if (result.isBlank()) {
            return key;
        }

        return result;
    }


    //telegram
    @Getter
    private final String telegramToken = get("TELEGRAM_TOKEN");
    @Getter
    private final String telegramUsername = get("TELEGRAM_USERNAME");

    //PostgreSQL
    @Getter
    private final String databaseUrl = get("DATABASE_URL");
    @Getter
    private final String databaseUsername = get("DATABASE_USERNAME");
    @Getter
    private final String databasePassword = get("DATABASE_PASSWORD");
}
