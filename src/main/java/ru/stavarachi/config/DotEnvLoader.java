package ru.stavarachi.config;

import io.github.cdimascio.dotenv.Dotenv;
import lombok.Getter;

public final class DotEnvLoader {
    private static final Dotenv dotenv = Dotenv.configure()
            .ignoreIfMissing()
            .load();

    private static String get(String key) {
        String result = dotenv.get(key);

        if (result.isBlank()) {
            return key;
        }

        return result;
    }

    //Telegram
    @Getter
    private static final String telegramToken = get("TELEGRAM_TOKEN");
    @Getter
    private static final String telegramUsername = get("TELEGRAM_USERNAME");

    //PostgreSQL
    @Getter
    private static final String databaseUrl = get("DATABASE_URL");
    @Getter
    private static final String databaseUsername = get("DATABASE_USERNAME");
    @Getter
    private static final String databasePassword = get("DATABASE_PASSWORD");

    //Admin
    @Getter
    private static final Long adminId = Long.parseLong(get("ADMIN_ID"));
}
