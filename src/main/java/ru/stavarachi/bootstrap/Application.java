package ru.stavarachi.bootstrap;

import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;
import ru.stavarachi.config.DotEnvLoader;


public final class Application {
    public static void initialize() {
        try {
            DotEnvLoader loader = new DotEnvLoader();

            TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);

            BotApplication application = new BotApplication(loader.getTelegramToken(), loader.getTelegramUsername());

            botsApi.registerBot(application);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }
}
